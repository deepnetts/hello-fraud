package hellofraud;

import deepnetts.core.DeepNetts;
import deepnetts.data.DataSets;
import deepnetts.data.MLDataItem;
import deepnetts.data.TabularDataSet;
import deepnetts.data.TrainTestSplit;
import deepnetts.data.norm.Standardizer;
import deepnetts.net.FeedForwardNetwork;
import deepnetts.net.NeuralNetwork;
import deepnetts.net.layers.activation.ActivationType;
import deepnetts.net.loss.LossType;
import deepnetts.net.train.opt.OptimizerType;
import deepnetts.tensor.Tensor1D;
import javax.visrec.ml.data.DataSet;

public class HelloFraud {

    public static void main(String[] args) throws Exception {
        DeepNetts.getInstance().setMaxThreads(1);

        // 1. Load data
        TabularDataSet<MLDataItem> data = DataSets.readCsv("dataset/creditcard-fraud.csv", 5, 1, true);

        // 2. Split
        TrainTestSplit split = data.trainTestSplit(0.8);
        DataSet<MLDataItem> trainingSet = split.getTrainingSet();
        DataSet<MLDataItem> testSet = split.getTestSet();

        // 3. Scale
        Standardizer scaler = new Standardizer(trainingSet);
        scaler.apply(trainingSet);

        // 4. Build
        FeedForwardNetwork network = FeedForwardNetwork.builder()
                .addInputLayer(5)
                .addFullyConnectedLayer(16, ActivationType.RELU)
                .addOutputLayer(1, ActivationType.SIGMOID)
                .lossFunction(LossType.CROSS_ENTROPY)
                .build();

        // 5. Train
        network.getTrainer()
                .setOptimizer(OptimizerType.SGD)
                .setLearningRate(0.01f)
                .setMaxEpochs(30);
        network.train(trainingSet);
        network.setNormalizer(scaler);

        // 6. Evaluate
        System.out.println(network.test(testSet));

        // 7. Save and load
        network.save("model/credit-card-fraud.dnet");
        FeedForwardNetwork model = NeuralNetwork.load("model/credit-card-fraud.dnet", FeedForwardNetwork.class);

        // 8. Predict
        // Run the program as it is.
        // This transaction looks suspicious...Oh, hello, Fraud!
        Tensor1D transaction = new Tensor1D(60, 3, 1, 1, 0);
        //                                  |   |  |  |  └ isCrossBorder: paid abroad (1 = yes, 0 = no)
        //                                  |   |  |  └─── isNewDevice:   unknown device (1 = yes, 0 = no)
        //                                  |   |  └────── isOnline:      paid online (1 = yes, 0 = no)
        //                                  |   └───────── hourOfDay:     0 to 23
        //                                  └───────────── amount:        in dollars

        // Let's take this transaction abroad (the last 0 became 1).
        // Uncomment the next line and run the program again. Does the fraud probability go up?
        //transaction = new Tensor1D(60, 3, 1, 1, 1); // $60 · 3 AM · Online · New device · Abroad

        // Want to say goodbye to fraud?
        // Uncomment the next line and run the program again.
        //transaction = new Tensor1D(42.10f, 13, 0, 0, 0); // $42.10 · 1 PM · In-store · Known device · At home

        float fraudScore = model.predict(transaction).getValues()[0];
        String prediction = fraudScore >= 0.5f ? "FRAUD" : "LEGITIMATE";

        System.out.println("Fraud probability: " + fraudScore + " (0 = legitimate, 1 = fraud)");
        System.out.println("Prediction:        " + prediction);
    }
}

# Hello Fraud

Train a neural network that spots card fraud, in one Java file of about 40 lines, with [Deep Netts](https://www.deepnetts.com).

> New to Deep Netts? Start with the [Getting Started guide](https://www.deepnetts.com/cookbook/getting-started/).
>
> Want every step explained? Follow the [Credit Card Fraud Detection walkthrough](https://www.deepnetts.com/cookbook/examples/classification/credit-card-fraud-detection/).

## Run it in 3 steps

1. Install **JDK 25** and **Maven 3.9+**.
2. Install **Deep Netts Core Pro** (once per computer): [download it](https://www.deepnetts.com/download/), unzip, then run
   `script\ImportToLocalMaven.bat` on Windows or `sh script/importToLocalMaven.sh` on macOS / Linux.
3. In this folder, run:

```bash
mvn compile exec:java
```

Using IntelliJ IDEA? Open this folder and run the **HelloFraud** configuration (top right corner).

## What you get

```
Accuracy (ACC): 0.8241206 ...

Fraud probability: 0.9402956 (0 = legitimate, 1 = fraud)
Prediction:        FRAUD
```

The network is right on 82% of payments it has never seen, then judges one new payment.

## Try it

[`HelloFraud.java`](src/main/java/hellofraud/HelloFraud.java), step 8, has three payments ready. Uncomment one and run again:

| Payment | Question |
|---|---|
| $60 at 3 AM, online, new device | Does the network call it fraud? |
| The same, but abroad | Does the fraud probability go up? |
| $42.10 at 1 PM, in a store, known device | Can you say goodbye to fraud? |

## How it works

| Step in the code | What it does | Learn more |
|---|---|---|
| 1. Load data | Reads 1,000 payments from [`dataset/creditcard-fraud.csv`](dataset/creditcard-fraud.csv) | [Loading Data](https://www.deepnetts.com/cookbook/developer-guide/loading-data/) |
| 2. Split | 80% to learn from, 20% to test on | [Preparing Data](https://www.deepnetts.com/cookbook/developer-guide/preparing-data/) |
| 3. Scale | Puts every input on a 0-1 scale | [Preparing Data](https://www.deepnetts.com/cookbook/developer-guide/preparing-data/) |
| 4. Build | A network with 5 inputs, 16 hidden neurons, 1 output | [Creating a Model](https://www.deepnetts.com/cookbook/developer-guide/creating-model/) |
| 5. Train | The network learns from the training data | [Training a Model](https://www.deepnetts.com/cookbook/developer-guide/training-model/) |
| 6. Evaluate | Tests it on the payments it has never seen | [Evaluating a Model](https://www.deepnetts.com/cookbook/developer-guide/evaluating-model/) |
| 7. Save and load | Stores the network in [`model/`](model) and reads it back | [Saving and Loading](https://www.deepnetts.com/cookbook/developer-guide/saving-loading/) |
| 8. Predict | Scores a new payment from 0 (legitimate) to 1 (fraud) | [Making Predictions](https://www.deepnetts.com/cookbook/developer-guide/making-predictions/) |

Each payment has 5 inputs, in this order: `amount`, `hourOfDay` (0-23), `isOnline`, `isNewDevice`, `isCrossBorder` (1 = yes, 0 = no).

## Troubleshooting

| Error | Fix |
|---|---|
| `Could not find artifact com.deepnetts:deepnetts-core-pro` | Do step 2 of [Run it in 3 steps](#run-it-in-3-steps). |
| `NoClassDefFoundError: jdk/incubator/vector/Vector` | Run the **HelloFraud** configuration, or add `--add-modules jdk.incubator.vector` to your VM options. |
| `FileNotFoundException` | Run from this folder (in your IDE, set it as the working directory). |

## Next steps

- [Credit Card Fraud Detection walkthrough](https://www.deepnetts.com/cookbook/examples/classification/credit-card-fraud-detection/): a larger fraud model, step by step
- [More examples](https://www.deepnetts.com/cookbook/examples/): regression, classification and images
- [Machine learning course](https://www.deepnetts.com/cookbook/course/) and [glossary](https://www.deepnetts.com/cookbook/glossary/): if the terms are new to you
- [API documentation](https://www.deepnetts.com/apidocs/index.html)
- [Fraud detection in production](https://www.deepnetts.com/solutions/fraud-detection/) or [contact the team](https://www.deepnetts.com/contact/)

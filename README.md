# Hello Fraud

![Java 25](https://img.shields.io/badge/Java-25-orange) ![Maven 3.9+](https://img.shields.io/badge/Maven-3.9%2B-blue) ![Deep Netts Core Pro 4.0.5](https://img.shields.io/badge/Deep_Netts_Core_Pro-4.0.5-brightgreen)

A minimal [Deep Netts](https://www.deepnetts.com) example that teaches a neural network to spot card fraud.

Give it a transaction, and it returns a fraud probability from 0 to 1: **fraud** from 0.5 up, **legitimate** below.

## Run it

Set up Java and Deep Netts with the [Getting Started guide](https://www.deepnetts.com/cookbook/getting-started/), then:

```bash
git clone https://github.com/deepnetts/hello-fraud.git
cd hello-fraud
mvn compile exec:java
```

In IntelliJ IDEA, open the `hello-fraud` folder and run the **HelloFraud** configuration (top right corner).

## Can You Trick the AI?

The starting transaction gets flagged as **fraud**. Can you change it so it passes as **legitimate**? Open [`HelloFraud.java`](src/main/java/hellofraud/HelloFraud.java), find this line in step 8, change the numbers and run again:

```java
Tensor1D transaction = new Tensor1D(60, 3, 1, 1, 0);
//                                  |   |  |  |  └ isCrossBorder: paid abroad (1 = yes, 0 = no)
//                                  |   |  |  └─── isNewDevice:   unknown device (1 = yes, 0 = no)
//                                  |   |  └────── isOnline:      paid online (1 = yes, 0 = no)
//                                  |   └───────── hourOfDay:     0 to 23
//                                  └───────────── amount:        in dollars
```

| Parameter | Current value (change it) | Meaning | More likely fraud | More likely legitimate |
|---|---|---|---|---|
| 1st | `60` | Amount in dollars | Large amount | Small amount |
| 2nd | `3` | Hour of day (0-23) | Night (0-5) | Rest of the day |
| 3rd | `1` | Online? (1 = yes, 0 = no) | Online (`1`) | In a store (`0`) |
| 4th | `1` | New device? (1 = yes, 0 = no) | New device (`1`) | Known device (`0`) |
| 5th | `0` | Abroad? (1 = yes, 0 = no) | Abroad (`1`) | At home (`0`) |

These are tendencies: the network weighs all five together, so one large value can outweigh the rest.

Not sure where to start? Try these:

| Try this | Values | Fraud probability |
|---|---|---|
| The starting transaction | `60, 3, 1, 1, 0` | about 0.92 |
| Same, but in the afternoon | `60, 14, 1, 1, 0` | about 0.88 |
| At night, in a store, on a known device | `60, 3, 0, 0, 0` | about 0.29 |
| An everyday purchase | `42.10f, 13, 0, 0, 0` | about 0.03 |

## How it works

| Step in the code | What it does | Learn more |
|---|---|---|
| 1. Load data | Reads 1,000 synthetic transactions from [`creditcard-fraud.csv`](dataset/creditcard-fraud.csv) | [Loading Data](https://www.deepnetts.com/cookbook/developer-guide/loading-data/) |
| 2. Split | 80% to learn from, 20% to test on | [Preparing Data](https://www.deepnetts.com/cookbook/developer-guide/preparing-data/) |
| 3. Scale | Standardizes the training inputs, so they are on a similar scale | [Preparing Data](https://www.deepnetts.com/cookbook/developer-guide/preparing-data/) |
| 4. Build | 5 inputs, 16 hidden neurons, 1 output | [Creating a Model](https://www.deepnetts.com/cookbook/developer-guide/creating-model/) |
| 5. Train | The network learns from the training data | [Training a Model](https://www.deepnetts.com/cookbook/developer-guide/training-model/) |
| 6. Evaluate | Tests it on transactions it has never seen | [Evaluating a Model](https://www.deepnetts.com/cookbook/developer-guide/evaluating-model/) |
| 7. Save and load | Stores the network in [`model/`](model) and reads it back | [Saving and Loading](https://www.deepnetts.com/cookbook/developer-guide/saving-loading/) |
| 8. Predict | Scores a new transaction from 0 (legitimate) to 1 (fraud) | [Making Predictions](https://www.deepnetts.com/cookbook/developer-guide/making-predictions/) |

## Troubleshooting

**Find your error below, click it, and follow the steps in order.**

<details>
<summary><b><code>mvn</code> is not recognized / command not found</b></summary>

1. Download and install [Maven 3.9+](https://maven.apache.org/install.html).
2. Add Maven's `bin` folder to your `PATH`.
3. Close the terminal and open a new one.
4. Run `mvn -v`. You should see the Maven version.
5. [Run the program](#run-it) again.

</details>

<details>
<summary><b><code>release version 25 not supported</code> or another Java version error</b></summary>

1. Run `mvn -v`.
2. Find the `Java version` line. It must start with `25`.
3. If it does not, install JDK 25.
4. Set the `JAVA_HOME` environment variable to the JDK 25 folder.
5. Open a new terminal and run `mvn -v` again to check.
6. In IntelliJ IDEA, also go to **File → Project Structure → Project → SDK** and pick 25.

</details>

<details>
<summary><b><code>Could not find artifact com.deepnetts:deepnetts-core-pro</code></b></summary>

Maven cannot find Deep Netts on your computer yet.

1. Do the installation in the [Getting Started guide](https://www.deepnetts.com/cookbook/getting-started/).
2. [Run the program](#run-it) again.
3. In IntelliJ IDEA, also click **Reload All Maven Projects** in the Maven tool window.

</details>

<details>
<summary><b><code>NoClassDefFoundError: jdk/incubator/vector/Vector</code></b></summary>

Java's Vector API, which Deep Netts uses, is switched off. Follow the line that matches how you run the program:

- **Terminal:** go to the `hello-fraud` folder, then run `mvn compile exec:java`. The setting is read from [`.mvn/jvm.config`](.mvn/jvm.config).
- **IntelliJ IDEA:** pick **HelloFraud** in the top right corner and click Run there, instead of the green arrow next to `main`.
- **Another IDE:** open the run configuration, add `--add-modules jdk.incubator.vector` to **VM options**, and run again.

</details>

<details>
<summary><b><code>FileNotFoundException</code></b></summary>

The program was started from the wrong folder, so it cannot find the data.

- **Terminal:** go to the `hello-fraud` folder (the one with `pom.xml`) and run the command again.
- **IDE:** open the run configuration, set **Working directory** to the `hello-fraud` folder, and run again.

</details>

<details>
<summary><b><code>WARNING: Using incubator modules</code> or <code>TrainAccuracy:0.0</code></b></summary>

Nothing to fix.

- The warning only says that Java's Vector API is switched on.
- During training, follow `TrainError` as it goes down. For accuracy, read `Accuracy (ACC)` after training.

</details>

## Next steps

| If you want to... | Go to |
|---|---|
| Build a larger fraud model, step by step | [Credit Card Fraud Detection walkthrough](https://www.deepnetts.com/cookbook/examples/classification/credit-card-fraud-detection/) |
| Use fraud detection in a Spring Boot app | [Fraud detection with Spring Boot](https://www.deepnetts.com/solutions/fraud-detection/) or [contact the team](https://www.deepnetts.com/contact/) |
| Try other problems | [More examples](https://www.deepnetts.com/cookbook/examples/) |
| Look up a class or method | [API documentation](https://www.deepnetts.com/apidocs/index.html) |
| Learn machine learning | [Course](https://www.deepnetts.com/cookbook/course/) and [glossary](https://www.deepnetts.com/cookbook/glossary/) |

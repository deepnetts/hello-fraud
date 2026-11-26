# Hello Fraud

![Java 25](https://img.shields.io/badge/Java-25-orange) ![Maven 3.9+](https://img.shields.io/badge/Maven-3.9%2B-blue) ![Deep Netts Core Pro 4.0.5](https://img.shields.io/badge/Deep_Netts_Core_Pro-4.0.5-brightgreen)

**Is this card payment fraud?** In this example, a small neural network learns to answer that, in one short Java file, using [Deep Netts](https://www.deepnetts.com).

It learns from 1,000 example payments, tests itself on ones it has not seen, and then judges a new one:

| You give it | It tells you |
|---|---|
| $60 · 3 AM · online · new device · not abroad | Fraud probability 0.94 → **FRAUD** |

> New to Deep Netts? Start with the [Getting Started guide](https://www.deepnetts.com/cookbook/getting-started/).
>
> Want every step explained? Follow the [Credit Card Fraud Detection walkthrough](https://www.deepnetts.com/cookbook/examples/classification/credit-card-fraud-detection/).

[Quick start](#quick-start) · [Be the fraudster](#be-the-fraudster) · [How it works](#how-it-works) · [Troubleshooting](#troubleshooting) · [Next steps](#next-steps)

## Quick start

You need **JDK 25** and **Maven 3.9+**.

### 1. Install Deep Netts Core Pro (once per computer)

[Download it](https://www.deepnetts.com/download/), unzip it, and open a terminal in the unzipped folder.

Windows:

```powershell
.\script\ImportToLocalMaven.bat
```

macOS / Linux:

```bash
sed 's/cd libs/cd lib/' script/importToLocalMaven.sh | bash
```

### 2. Get the project

```bash
git clone https://github.com/deepnetts/hello-fraud.git
cd hello-fraud
```

### 3. Run it

```bash
mvn compile exec:java
```

Using IntelliJ IDEA? Open the `hello-fraud` folder and run the **HelloFraud** configuration (top right corner).

## What you get

At the end of the output:

```text
Fraud probability: 0.9402956 (0 = legitimate, 1 = fraud)
Prediction:        FRAUD
```

Just above it is the report card: `Accuracy (ACC): 0.82...` means the network was right on 82% of payments it had never seen.

## Be the fraudster

You stole a card. It is 3 AM, and you try to spend $60 online from your own phone. The network catches you.

**Can you get your payment through?**

Open [`HelloFraud.java`](src/main/java/hellofraud/HelloFraud.java), go to step 8 and edit the first payment:

```java
Tensor1D transaction = new Tensor1D(60, 3, 1, 1, 0);
//                                  |   |  |  |  └ isCrossBorder: paid abroad (1 = yes, 0 = no)
//                                  |   |  |  └─── isNewDevice:   unknown device (1 = yes, 0 = no)
//                                  |   |  └────── isOnline:      paid online (1 = yes, 0 = no)
//                                  |   └───────── hourOfDay:     0 to 23
//                                  └───────────── amount:        in dollars
```

1. Change **one** value.
2. Run the program again.
3. Did the fraud probability go down? Keep going until it says `LEGITIMATE`.

Which change helped you the most? That is a clue to what the network has learned.

Step 8 also has two ready-made payments: uncomment one and run again.

## How it works

| Step in the code | What it does | Learn more |
|---|---|---|
| 1. Load data | Reads 1,000 synthetic payments from [`creditcard-fraud.csv`](dataset/creditcard-fraud.csv) | [Loading Data](https://www.deepnetts.com/cookbook/developer-guide/loading-data/) |
| 2. Split | 80% to learn from, 20% to test on | [Preparing Data](https://www.deepnetts.com/cookbook/developer-guide/preparing-data/) |
| 3. Scale | Puts the training inputs on a 0-1 scale | [Preparing Data](https://www.deepnetts.com/cookbook/developer-guide/preparing-data/) |
| 4. Build | 5 inputs, 16 hidden neurons, 1 output | [Creating a Model](https://www.deepnetts.com/cookbook/developer-guide/creating-model/) |
| 5. Train | The network learns from the training data | [Training a Model](https://www.deepnetts.com/cookbook/developer-guide/training-model/) |
| 6. Evaluate | Tests it on payments it has never seen | [Evaluating a Model](https://www.deepnetts.com/cookbook/developer-guide/evaluating-model/) |
| 7. Save and load | Stores the network in [`model/`](model) and reads it back | [Saving and Loading](https://www.deepnetts.com/cookbook/developer-guide/saving-loading/) |
| 8. Predict | Scores a new payment from 0 (legitimate) to 1 (fraud) | [Making Predictions](https://www.deepnetts.com/cookbook/developer-guide/making-predictions/) |

## Troubleshooting

**Find your error below, click it, and follow the steps in order.**

<details>
<summary><b><code>mvn</code> is not recognized / command not found</b></summary>

1. Download and install [Maven 3.9+](https://maven.apache.org/install.html).
2. Add Maven's `bin` folder to your `PATH`.
3. Close the terminal and open a new one.
4. Run `mvn -v`. You should see the Maven version.
5. [Run the program](#3-run-it) again.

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

1. Do [step 1 of Quick start](#1-install-deep-netts-core-pro-once-per-computer).
2. Check that each install command ends with `BUILD SUCCESS`.
3. [Run the program](#3-run-it) again.
4. In IntelliJ IDEA, also click **Reload All Maven Projects** in the Maven tool window.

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

| I want to... | Go to |
|---|---|
| Build a larger fraud model, step by step | [Credit Card Fraud Detection walkthrough](https://www.deepnetts.com/cookbook/examples/classification/credit-card-fraud-detection/) |
| Try other problems | [More examples](https://www.deepnetts.com/cookbook/examples/) |
| Learn machine learning | [Course](https://www.deepnetts.com/cookbook/course/) and [glossary](https://www.deepnetts.com/cookbook/glossary/) |
| Look up a class or method | [API documentation](https://www.deepnetts.com/apidocs/index.html) |
| Use fraud detection in production | [Fraud detection solution](https://www.deepnetts.com/solutions/fraud-detection/) or [contact the team](https://www.deepnetts.com/contact/) |

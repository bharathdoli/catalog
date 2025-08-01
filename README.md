Shamir's Secret Sharing – Catalog Placement Assignment

This project is a solution for the Catalog placement assignment based on Shamir's Secret Sharing algorithm.

The objective is to recover the secret constant `c`, which is the value of the polynomial at x = 0, using a set of encoded (x, y) points. The input is provided in JSON format and contains values encoded in various number bases.

Problem Summary

The input JSON file contains:
- A total of `n` encoded points
- A minimum threshold `k` (number of points needed to reconstruct the secret)
- Each point includes:
  - A key (used as the x-coordinate)
  - A base and a value (which together represent the encoded y-coordinate)

Steps to solve the problem:
1. Parse the JSON and extract the first `k` (x, y) points.
2. Decode each y-value to base-10 using the provided base.
3. Use Lagrange interpolation to compute the polynomial value at x = 0.
4. Output the constant term `c`, which is the secret.

Files Included

- `SecretSharing.java`: Main Java code that reads the input, decodes the values, and calculates the secret using Lagrange interpolation and BigInteger arithmetic.
- `testcase.json`: Contains the second test case provided in the assignment.

How to Compile and Run

1. Make sure you have Java installed.
2. Download the `org.json` library from:
   https://mvnrepository.com/artifact/org.json/json/20240303

3. Place the JAR file (e.g., `json-20240303.jar`) in the same folder as the code.

4. Compile the Java file:

javac -cp .;json-20240303.jar SecretSharing.java


5. Run the program:

java -cp .;json-20240303.jar SecretSharing


Expected Output:

When run with the provided second test case (testcase.json), the correct output is:

272038429750321025


This is the constant term `c` of the polynomial, reconstructed using Lagrange interpolation.

Author:

Bharath Doli  
Submitted for Catalog Placement Assignment – August 2025





import java.io.*;
import java.math.BigInteger;
import java.util.*;
import org.json.*;

public class SecretSharing {

    static class Point {
        BigInteger x, y;
        Point(BigInteger x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
    }

    static BigInteger decode(String value, int base) {
        return new BigInteger(value, base);
    }

    public static void main(String[] args) throws Exception {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("testcase.json"))) {
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
        }

        JSONObject obj = new JSONObject(sb.toString());

        JSONObject keys = obj.getJSONObject("keys");
        int n = keys.getInt("n");
        int k = keys.getInt("k");

        List<Point> points = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            String key = String.valueOf(i);
            if (!obj.has(key)) continue;

            JSONObject pointObj = obj.getJSONObject(key);
            int base = pointObj.getInt("base");
            String value = pointObj.getString("value");
            BigInteger y = decode(value, base);
            points.add(new Point(BigInteger.valueOf(i), y));
        }

        if (points.size() < k) {
            System.err.println("Error: Not enough points for interpolation. Needed: " + k + ", Found: " + points.size());
            return;
        }

        List<Point> selectedPoints = points.subList(0, k);

        BigInteger totalNumerator = BigInteger.ZERO;
        BigInteger totalDenominator = BigInteger.ONE;

        for (int i = 0; i < k; i++) {
            BigInteger xi = selectedPoints.get(i).x;
            BigInteger yi = selectedPoints.get(i).y;

            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (j == i) continue;
                BigInteger xj = selectedPoints.get(j).x;

                numerator = numerator.multiply(xj.negate());
                denominator = denominator.multiply(xi.subtract(xj));
            }

            totalNumerator = totalNumerator.multiply(denominator)
                    .add(yi.multiply(numerator).multiply(totalDenominator));
            totalDenominator = totalDenominator.multiply(denominator);

            BigInteger gcd = totalNumerator.gcd(totalDenominator);
            totalNumerator = totalNumerator.divide(gcd);
            totalDenominator = totalDenominator.divide(gcd);
        }

        BigInteger secret = totalNumerator.divide(totalDenominator);

        System.out.println(secret);
    }
}

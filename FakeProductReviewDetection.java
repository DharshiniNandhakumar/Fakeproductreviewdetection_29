import java.util.Scanner;

public class FakeProductReviewDetection 
{
    static String[] fakeWords = {
        "fake", "worst", "bad", "waste", "cheat",
        "poor", "duplicate", "low quality", "not good"
    };
    static String[] genuineWords = {
        "good", "excellent", "best", "amazing",
        "nice", "original", "perfect", "worth"
    };
    public static String predictReview(String review) {
        review = review.toLowerCase();

        int fakeScore = 0;
        int genuineScore = 0;

        for (String word : fakeWords) {
            if (review.contains(word)) {
                fakeScore++;
            }
        }

        for (String word : genuineWords) {
            if (review.contains(word)) {
                genuineScore++;
            }
        }

        if (fakeScore > genuineScore) {
            return "Fake Review ";
        } else {
            return "Genuine Review ";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Fake Product Review Detection System ===");

        while (true) {
            System.out.print("\nEnter product review (or type exit): ");
            String review = sc.nextLine();

            if (review.equalsIgnoreCase("exit")) {
                System.out.println("Program Terminated");
                break;
            }

            String result = predictReview(review);
            System.out.println("Result: " + result);
        }

        sc.close();
    }
}

public class LoanProcessingQA {

    static int passed = 0;
    static int total = 0;

    static void test(String name, String result, boolean expectedPass) {

        total++;

        boolean actualPass = result != null;

        if (actualPass == expectedPass) {
            System.out.println("PASS - " + name);
            System.out.println(result);
            passed++;
        } else {
            System.out.println("FAIL - " + name);
        }
    }

    public static void main(String[] args) {

        test("Minimum Age",
                LoanProcessingSystem.processLoan(
                        "C1", 18, 50000, 0, 700,
                        "Private", 300000, 60), true);

        test("Maximum Age",
                LoanProcessingSystem.processLoan(
                        "C2", 65, 50000, 0, 700,
                        "Private", 300000, 60), true);

        test("Invalid Age",
                LoanProcessingSystem.processLoan(
                        "C3", 17, 50000, 0, 700,
                        "Private", 300000, 60), true);

        test("Invalid Salary",
                LoanProcessingSystem.processLoan(
                        "C4", 30, 0, 0, 700,
                        "Private", 300000, 60), true);

        test("Poor Credit Score",
                LoanProcessingSystem.processLoan(
                        "C5", 30, 50000, 0, 400,
                        "Private", 300000, 60), true);

        test("Government Employee",
                LoanProcessingSystem.processLoan(
                        "C6", 30, 50000, 0, 700,
                        "Government", 300000, 60), true);

        test("Private Employee",
                LoanProcessingSystem.processLoan(
                        "C7", 30, 50000, 0, 700,
                        "Private", 300000, 60), true);

        test("Self Employed",
                LoanProcessingSystem.processLoan(
                        "C8", 30, 50000, 0, 700,
                        "Self-Employed", 300000, 60), true);

        test("Large Loan",
                LoanProcessingSystem.processLoan(
                        "C9", 30, 50000, 0, 700,
                        "Private", 2000000, 60), true);

        test("High Existing Loan",
                LoanProcessingSystem.processLoan(
                        "C10", 30, 50000, 2000000, 700,
                        "Private", 300000, 60), true);

        System.out.println("\nTests Passed: " + passed + "/" + total);
    }
}

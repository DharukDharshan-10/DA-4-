public class LoanProcessingSystem {

    public static String processLoan(
            String customerId,
            int age,
            double salary,
            double existingLoan,
            int creditScore,
            String employmentType,
            double requestedLoan,
            int tenure) {

        if (age < 18 || age > 65)
            return "REJECTED: Invalid age";

        if (salary <= 0)
            return "REJECTED: Invalid salary";

        if (creditScore < 500)
            return "REJECTED: Poor credit score";

        if (existingLoan > salary * 20)
            return "REJECTED: Existing loan exceeds threshold";

        double dti = ((existingLoan / 12) / salary) * 100;

        if (dti > 50)
            return "REJECTED: High debt-to-income ratio";

        double interestRate;

        switch (employmentType) {
            case "Government":
                interestRate = 7.0;
                break;
            case "Private":
                interestRate = 8.0;
                break;
            case "Self-Employed":
                interestRate = 9.0;
                break;
            default:
                interestRate = 10.0;
        }

        double eligibleLoan = salary * 20;

        if (requestedLoan <= 0)
            return "REJECTED: Invalid loan amount";

        if (requestedLoan > eligibleLoan)
            return "REJECTED: Requested loan exceeds eligibility";

        double monthlyRate = interestRate / 1200;

        double emi = (requestedLoan * monthlyRate *
                Math.pow(1 + monthlyRate, tenure)) /
                (Math.pow(1 + monthlyRate, tenure) - 1);

        return "APPROVED | Customer: " + customerId +
                " | DTI: " + String.format("%.2f", dti) +
                "% | Eligible Loan: " + eligibleLoan +
                " | Interest: " + interestRate +
                "% | EMI: " + String.format("%.2f", emi);
    }

    public static void main(String[] args) {

        System.out.println(processLoan(
                "C101",
                30,
                50000,
                50000,
                750,
                "Private",
                500000,
                60
        ));
    }
}

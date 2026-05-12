public class FamilyTest {
    public static void main(String[] args) {
        FamilyWallet fatherWallet = FamilyWallet.getInstance();
        fatherWallet.spendMoney("aaw", 2000);

        FamilyWallet motherWallet = FamilyWallet.getInstance();
        motherWallet.spendMoney("eej", 20000);

        FamilyWallet childWallet = FamilyWallet.getInstance();
        childWallet.spendMoney("huuhed", 5000);

        if (fatherWallet == motherWallet && motherWallet == childWallet) {
            System.out.println("\nBuh gishuud neg hetewchnees mungu hereglelee.");
        }
    }
}

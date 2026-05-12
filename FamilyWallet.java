public class FamilyWallet {
    private static FamilyWallet instance;
    private int balance = 100000;

    private FamilyWallet() {
        System.out.println("---Ger buliin dundiin hetewch uuslee!---");
    }

    public static FamilyWallet getInstance() {
        if (instance == null) {
            instance = new FamilyWallet();
        }
        return instance;
    }

    public synchronized void spendMoney(String memberName, int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println(memberName + " " + amount + "tugrug zartsuullaa. (Uldegdel: " + balance + "tugrug)");
        } else {
            System.out.println(memberName + ", mungu hureltsehgui baina!");
        }
    }
}

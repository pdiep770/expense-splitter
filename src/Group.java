import java.util.ArrayList;
import java.util.HashMap;

public class Group {
    private ArrayList<String> people;
    private ArrayList<Expense> expenses;

    public Group() {
        people = new ArrayList<>();
        expenses = new ArrayList<>();

    }

    public void addPerson(String name) {
        people.add(name);
    }

    public void addExpense(Expense e) {
        expenses.add(e);
    }

    public void printExpenses() {
        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            String dollars = String.format("%.2f", e.getAmountCents() / 100.0);
            System.out.println(e.getPayer() + " paid $" + dollars + " for " + e.getDescription() + " (split: "
                    + e.getSplitBetween() + ")");
        }
    }

    public HashMap<String, Integer> getBalances() {
        HashMap<String, Integer> balances = new HashMap<>();

        for (int i = 0; i < people.size(); i++) {
            String person = people.get(i);
            balances.put(person, 0);
        }

        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);
            String payer = e.getPayer();
            int amount = e.getAmountCents();
            ArrayList<String> splitBetween = e.getSplitBetween();

            balances.put(payer, balances.getOrDefault(payer, 0) + amount);

            if (!splitBetween.isEmpty()) {
                int share = amount / splitBetween.size();
                for (int j = 0; j < splitBetween.size(); j++) {
                    String person = splitBetween.get(j);
                    balances.put(person, balances.getOrDefault(person, 0) - share);
                }
            }
        }

        return balances;
    }

    public void printBalances() {
        HashMap<String, Integer> balances = getBalances();
        for (int i = 0; i < people.size(); i++){
            String name = people.get(i);
            int cents = balances.get(name);
            String dollars = String.format("%.2f", cents / 100.0);
            
            System.out.println(name + ": $" + dollars);

        }

    }
}

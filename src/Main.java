import java.beans.beancontext.BeanContext;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Group g = new Group();
        g.addPerson("Ana");
        g.addPerson("Ben");
        g.addPerson("Cy");

        ArrayList<String> dinnerSplit = new ArrayList<>();
        dinnerSplit.add("Ana");
        dinnerSplit.add("Ben");
        dinnerSplit.add("Cy");
        Expense Dinner = new Expense("Ana", 6000, "dinner", dinnerSplit);
        g.addExpense(Dinner);

        ArrayList<String> cabSplit = new ArrayList<>();
        cabSplit.add("Ben");
        cabSplit.add("Cy");
        Expense Cab = new Expense("Ben", 3000, "cab", cabSplit)

        g.printExpenses();
        System.out.println();
        g.printBalances();
    }
}

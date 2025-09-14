package Asik1_sdp;

public class Main {
    public static void main(String[] args) {
        BuilderTV director = new BuilderTV();

        TV smartTV = director.buildSmartTV();
        TV budgetTV = director.buildBudgetTV();

        System.out.println(smartTV);
        System.out.println(budgetTV);
    }
}

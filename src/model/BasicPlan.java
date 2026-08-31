package model;

public class BasicPlan implements SubscriptionPlan {

    @Override
    public int getMaxEnrollments() {
        return 3;
    }

    @Override
    public String getPlanName() {
        return "BASIC";
    }

    @Override
    public String toString() {
        return "BasicPlan (máx. 3 cursos)";
    }
}

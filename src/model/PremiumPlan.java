package model;

public class PremiumPlan implements SubscriptionPlan {

    @Override
    public int getMaxEnrollments() {
        return Integer.MAX_VALUE;
    }

    @Override
    public String getPlanName() {
        return "PREMIUM";
    }

    @Override
    public String toString() {
        return "PremiumPlan (ilimitado)";
    }
}

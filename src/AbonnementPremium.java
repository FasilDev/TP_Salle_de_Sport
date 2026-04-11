public class AbonnementPremium extends Abonnement {
    public int seanceCoach;

    @Override
    public boolean permetAccesSauna() {
        return true;
    }

    @Override
        public int seanceCoachInclus() {
            return seanceCoach;
        }
    }

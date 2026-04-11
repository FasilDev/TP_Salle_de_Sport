public class AbonnementBasic extends Abonnement {
    @Override
    public boolean permetAccesSauna() {
       return false;
   }
   @Override
    public int seanceCoachInclus() {
       return 0;
   }
}

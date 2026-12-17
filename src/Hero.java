public class Hero {
      private boolean isHero;
      private boolean stillAlive;
      private boolean stillActive;
      private int yearsOfHero;
      
      public Hero() {
         isHero = true;
         stillAlive = true;
         yearsOfHero = 25;
      }
      
      public Hero(boolean isHero, boolean stillAlive, int yearsOfHero) {
         this.isHero = isHero;
         this.stillAlive = stillAlive;
         this.yearsOfHero = yearsOfHero;
      }
      
      public boolean stillActive() {
         boolean activeCheck;
         if(stillActive && stillAlive == true) {
               activeCheck = true;
         } else {
               activeCheck = false;
         }
         return activeCheck;
      
      }
      public String toString() { 
         return "Status: " + isHero + ", still alive: " + stillAlive + ", years active: " + yearsOfHero; 
      }
}
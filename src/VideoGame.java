public class VideoGame {
   // instance variables
   private String videoGameTitle;
   private boolean playable;
   private double rating;
   private static int npcs;
   private Hero hero;
   public static int numberOfNpcs = 0;
   
   // constructors
   public VideoGame() {
      videoGameTitle = "Halo Infinite";  
      playable = true;
      rating = 9.5;
      npcs = 20000;
      hero = new Hero();
      
      numberOfNpcs++;
   }
   
   public VideoGame(String videoGameTitle, boolean playable, double rating, int npcs, Hero hero) {
      this.videoGameTitle = videoGameTitle;
      this.playable = playable;
      this.rating = rating;
      this.npcs = npcs;
      this.hero = hero;
      
      numberOfNpcs++;
      
  }
  public String getVideoGameTitle() {
      return videoGameTitle; 
  }
  public void setVideoGameTitle(String videoGameTitle) {
      this.videoGameTitle = videoGameTitle;
  }
  public boolean isPlayable() {
      return playable;  
  }
  public void setPlayable(boolean playable) {
      this.playable = playable;
  }
  public double getRating() {
      return rating;    
  }
  public void setRating(double rating) {
      this.rating = rating; 
  }
  public static int getNpcs() {
      return npcs;  
  }
  public void setNpcs(int npcs) {
      this.npcs = npcs; 
  }
  public Hero getHero() {
      return hero;   
  }
  public void setHero(Hero hero) {
      this.hero = hero;
  }
}
public class VideoGame {
   // instance variables
   private String videoGameTitle;
   private boolean playable;
   private double rating;
   private int npcs;
   private Hero hero;
   public static int numberOfNpcs = 0;
   
   // constructors
   public VideoGame() {
      videoGameTitle = "Halo Infinite";  
      playable = True;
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
      this.Hero = hero;
      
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
  public void setPlayable(boolean isPlayable) {
      this.isPlayable = isPlayable;
  
  }
  public double getRating() {
      return getRating;
      
  }
      
      
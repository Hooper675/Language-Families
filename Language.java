public class Language {
  protected String name;
  protected int numSpeakers;
  protected String regionsSpoken;
  protected String wordOrder; 

  Language (String LangName, int speakers, String regions, String WdOrder){
    this.name = LangName;
    this.numSpeakers = speakers;
    this.regionsSpoken = regions;
    this.wordOrder = WdOrder;
  }

  public void getInfo(){
    System.out.println(this.name 
    + " is spoken by " + this.numSpeakers 
    +" people mainly in " + this.regionsSpoken + ".");
    
    System.out.println("The language follows the word order: " + this.wordOrder + ".");
  }

  

  public static void main(String[] args){
    Language vietnamese = new Language("Vietnamese",86000000,"Southeast Asia", "subject-helping verb-verb");
    vietnamese.getInfo();
    Mayan akatek = new Mayan("Akatek",120000);
    akatek.getInfo();
    SinoTibetan Chinese = new SinoTibetan("Mandarin Chinese",1110000000);
    Chinese.getInfo();
    SinoTibetan nonChinese = new SinoTibetan("Burmese",43000000);
    nonChinese.getInfo();
    Afroasiatic arab = new Afroasiatic("Arabic", 313000000);
    arab.getInfo();
    Afroasiatic egypt = new Afroasiatic("Egyptian", 495000000);
    egypt.getInfo();
  }
}
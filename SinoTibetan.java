class SinoTibetan extends Language {
  SinoTibetan(String LangName, int speakers){
    super(LangName,speakers,"Asia", "subject-object-verb");
    if (LangName.contains("Chinese")){
      this.wordOrder = "subject-verb-object";
    }
   }
}
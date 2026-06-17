class Afroasiatic extends Language {
  Afroasiatic(String LangName, int speakers) {
    super(LangName, speakers, "North Africa", "subject-object-verb");
    if (LangName.contains("Arabic")) {
      this.wordOrder = "subject-verb-object";
    }
  }
}
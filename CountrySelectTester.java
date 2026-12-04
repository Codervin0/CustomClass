public class CountrySelectTester {
   public static void main(String[] args) { 
      Union eU = new Union("European Union");
      
      CountrySelect defaultCountry = new CountrySelect();
      CountrySelect uSA = new CountrySelect("USA", 342, 30.1, true);
      CountrySelect uSABasicInfo = new CountrySelect("USA", true);
      
      System.out.println(eU);
      System.out.println(defaultCountry);
      System.out.println(uSA);
      System.out.println(uSABasicInfo);
      
   }
      
      
}
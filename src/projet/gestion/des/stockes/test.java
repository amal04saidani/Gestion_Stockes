
package projet.gestion.des.stockes;

public class test {
      public static void main(String[] args) {
        
       medicaments []med = new medicaments[5];
        med[0] = new Antibiotique( "thermophyle" ,"Clamoxyl 500", 4432, 5910, "18/02/2010");
        med[1] = new Antibiotique("thermophyle","Augmentin", 4433, 7850, "14/11/2010");
        med[2] = new AntiInflamatoire("stéroïdien", 8,"Maxilase", 4434, 3880 , "28/04/2010");
        med[3] = new Homeopatique("saccharose","oscillococcinum", 4435, 8750, "23/12/2010");
        med[4] = new AntiInflamatoire("stéroïdien", 6,"Slupred", 4436, 13980, "28/04/2010");


        

        for(int i = 0; i < med.length; i++) {
            System.out.println(med[i].toString() + " taxe " + med[i].claculTaxeApplication());
           if (med[i] instanceof Homeopatique) {
                System.out.println("Non Remboursable");
            } else if (med[i] instanceof Antibiotique) {
                System.out.println("Remboursable à " +((Antibiotique) med[i]).remboursement());
            } else {
                System.out.println("Remboursable à " + ((AntiInflamatoire ) med[i]).remboursement());
            }

        }
        pharmacie ph = new pharmacie(100);
        for (int i = 0; i < med.length; i++) {
            ph.ajouter(med[i]);
            ph.affichage("Antibiotique");
          

        }


    }   
}

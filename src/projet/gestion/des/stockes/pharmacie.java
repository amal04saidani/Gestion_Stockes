
package projet.gestion.des.stockes;
public class pharmacie {
    private  medicaments[]lesMedicaments;
    private int nbMedicaments;
    
    //constructeur
    public pharmacie(int taille)
    {
       lesMedicaments= new medicaments[taille];
        nbMedicaments = 0;
    }
    
      public String toString() {
        String resultat = null;
        for(int i=0; i< nbMedicaments; i++){
            resultat = resultat + lesMedicaments[i].toString() +"\n";}
            return resultat;
      }
    public void ajouter(medicaments medicament){
        if(nbMedicaments < lesMedicaments.length){
            lesMedicaments[nbMedicaments ++] =medicament;}
        else{
            System.out.println("erreur l'ajout est impossible");
        }    
        }
     public int recherche(int reference) {
        int i = 0, indice = -1;
        while (i < nbMedicaments && lesMedicaments[i].reference != reference) {
            i++;
        }
        if (i < nbMedicaments) {
            indice = i;

        }
        return indice;
    }
public void supprimer(int reference) {
        if (nbMedicaments != 0) {
            int i = 0;
            while (i < nbMedicaments && lesMedicaments[i].reference != reference) {
                i++;
            }
            if (i < nbMedicaments) {
                for (int j = i; j < nbMedicaments - 1; j++) {
                    lesMedicaments[j] = lesMedicaments[j + 1];
                    nbMedicaments--;
                }
            } else {
                System.out.println("Erreur : Reference introvable :");
            }

        } else {
            System.out.println("Erruer : Stock est vide !!!!!");
        }

    }
  public void affichage(String categorie) {
        String nomCategorie = "class " + categorie;
        String nomClasse;
        System.out.println("Liste des m dicaments de cat gorie " + categorie);
        for (int i = 0; i < nbMedicaments; i++) {
            nomClasse = lesMedicaments[i].getClass().toString();
            if (nomCategorie.equals(nomClasse)) {
                System.out.println(lesMedicaments[i].toString());
            }

        }
    }
}


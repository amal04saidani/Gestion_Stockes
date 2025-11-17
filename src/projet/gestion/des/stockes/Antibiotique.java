
package projet.gestion.des.stockes;

public class Antibiotique extends medicaments implements Remboursable {
    protected String bacterie;

    public Antibiotique(String bacterie,String libelle, int reference, float prix, String dateFabrications) {
        super(libelle, reference, prix, dateFabrications);
        this.bacterie = bacterie;
    }

    public Antibiotique() {
        super();
    }
    
    @Override
    public String toString() {
        return "Antibiotique{" + "bacterie=" + bacterie + '}';
    }

    @Override
    public float claculTaxeApplication() {
        float taux;
        switch(bacterie){
           case"thermophyle":
                taux=0.1F;
                break; 
            case"mesophyle":
                taux=0.12F;
                break;
            default:
                taux=0.15F;
                break;
        }return prix*taux;
    }

    @Override
    public float remboursement() {
        return prix*0.9F;
 }
}

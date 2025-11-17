
package projet.gestion.des.stockes;

public class AntiInflamatoire extends medicaments implements Remboursable {
    protected String molecule;
    protected int acidite;

    public AntiInflamatoire(String molecule,int acidite,String libelle, int reference, float prix, String dateFabrications){
        super(libelle, reference, prix, dateFabrications);
        this.molecule = molecule;
        this.acidite = acidite;
    }
    public AntiInflamatoire() {
    }

    @Override
    public String toString() {
        return "AntiInflamatoire{" + "molecule=" + molecule + ", acidite=" + acidite + '}';
    }

    @Override
    public float remboursement() {
       return prix*0.8F;
    }

    @Override
    public float claculTaxeApplication() {
        float taux;
        switch(molecule){
           case"steroide":
                taux=0.1F;
                break; 
            case" non steroide":
                taux=0.15F;
                break;     
            default:
                taux=0.2F;
                break;
        }return prix*taux;
    }
   }

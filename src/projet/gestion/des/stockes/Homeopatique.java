
package projet.gestion.des.stockes;

public class Homeopatique extends medicaments {
    protected String plante;

    public Homeopatique() {
    }

    public Homeopatique(String plante,String libelle, int reference, float prix, String dateFabrications) {
        super(libelle, reference, prix, dateFabrications);
        this.plante = plante;
    }

    @Override
    public String toString() {
        return "Homeopatique{" + "plante=" + plante + '}';
    }

    @Override
    public float claculTaxeApplication() {
        return prix*0.2F;
}}

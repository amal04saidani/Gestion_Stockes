
package projet.gestion.des.stockes;

public abstract class medicaments {
    protected String libelle,dateFabrications;
    protected int reference;
    protected float prix;
    //protected String dateFabrications;

    public medicaments() {
    }

    public medicaments(String Alibelle, int reference, float prix, String dateFabrications) {
       libelle = Alibelle;
        this.reference = reference;
        this.prix = prix;
        this.dateFabrications = dateFabrications;
    }

    @Override
    public String toString() {
        return "medicaments{" + "libelle=" + libelle + ", reference=" + reference + ", prix=" + prix + ", dateFabrications=" + dateFabrications + '}';
    }
    public abstract float claculTaxeApplication();
}

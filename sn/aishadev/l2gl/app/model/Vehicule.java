package sn.aishadev.l2gl.app.model;

public class Vehicule extends Entite {

    private String immat;
    private String marque;
    private int km;
    private EtatVehicule etat;

    public Vehicule(Long id, String immat, String marque, int km) {
        super(id);
        this.immat = immat;
        this.marque = marque;
        this.km = km;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    public String getImmat() { return immat; }
    public String getMarque() { return marque; }
    public int getKm() { return km; }
    public EtatVehicule getEtat() { return etat; }

    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    @Override
    public void afficher() {
        System.out.println("Vehicule: " + immat + " | " + marque + " | " + km + " km | " + etat);
    }
}
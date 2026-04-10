package sn.aishadev.l2gl.app.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Location extends Entite {

    private Vehicule vehicule;
    private LocalDate debut;
    private LocalDate fin;

    public Location(Long id, Vehicule vehicule, LocalDate debut) {
        super(id);
        this.vehicule = vehicule;
        this.debut = debut;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public void terminer(LocalDate fin) {
        if (fin.isBefore(debut)) {
            throw new IllegalArgumentException("Date de fin invalide");
        }
        this.fin = fin;
    }

    public long dureeJours() {
        if (fin == null) return 0;
        return ChronoUnit.DAYS.between(debut, fin);
    }

    @Override
    public void afficher() {
        System.out.println("Location: " + vehicule.getImmat() + " | Durée: " + dureeJours() + " jours");
    }
}
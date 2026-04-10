package sn.aishadev.l2gl.app.model;

public abstract class Entite implements Identifiable {

    protected final Long id;

    public Entite(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID invalide");
        }
        this.id = id;
    }

    @Override
    public Long getId() {
        return id;
    }

    // Méthode abstraite : chaque classe doit redéfinir son affichage
    public abstract void afficher();
}
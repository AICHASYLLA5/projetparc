package sn.aishadev.l2gl.app.service;

import sn.aishadev.l2gl.app.model.Vehicule;
import sn.aishadev.l2gl.app.model.LigneRapport;
import sn.aishadev.l2gl.app.repo.CrudMemoire;

import java.util.List;

public class ServiceVehicule {

    private CrudMemoire<Vehicule> repo;

    public ServiceVehicule(CrudMemoire<Vehicule> repo) {
        this.repo = repo;
    }

    public List<LigneRapport> genererRapport() {
        return repo.findAll().stream()
                .map(v -> new LigneRapport(
                        v.getImmat(),
                        v.getMarque(),
                        v.getEtat(),
                        v.getKm()
                ))
                .toList();
    }

    public List<Vehicule> aReviser() {
        return repo.findAll().stream()
                .filter(v -> v.getKm() > 100000)
                .toList();
    }
}
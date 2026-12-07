
package org.example.modele;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Planning {

    private final LocalDateTime debut;
    private final LocalDateTime fin;
    private final List<Vol> vols = new ArrayList<>();

    public Planning(LocalDateTime debut, LocalDateTime fin) {

        if (debut == null || fin == null || !fin.isAfter(debut)) {
            throw new IllegalArgumentException("La période du planning est invalide.");
        }

        this.debut = debut;
        this.fin = fin;
    }

    public void planifierVol(Vol vol) {

        verifierVol(vol, vols);

        vols.add(vol);
    }

    public void planifierVols(List<Vol> volsAPlanifier) {

        if (volsAPlanifier == null) {
            throw new IllegalArgumentException("La liste des vols ne peut pas être null.");
        }

        List<Vol> volsTemporaires = new ArrayList<>(vols);

        for (Vol vol : volsAPlanifier) {
            verifierVol(vol, volsTemporaires);
            volsTemporaires.add(vol);
        }

        vols.addAll(volsAPlanifier);
    }

    private void verifierVol(Vol vol, List<Vol> volsExistants) {

        if (vol == null) {
            throw new IllegalArgumentException("Le vol ne peut pas être null.");
        }

        if (vol.getEtat() == EtatVol.ANNULE || vol.getEtat() == EtatVol.TERMINE) {
            throw new IllegalStateException("Un vol annulé ou terminé ne peut pas être planifié.");
        }

        LocalDateTime depart = vol.getDateHeureDepart();
        LocalDateTime arrivee = vol.getDateHeureArrivee();

        if (depart == null || arrivee == null
                || depart.isBefore(debut) || depart.isAfter(fin)
                || arrivee.isBefore(debut) || arrivee.isAfter(fin)) {
            throw new IllegalArgumentException("Le vol doit être entièrement compris dans la période du planning.");
        }

        for (Vol volExistant : volsExistants) {
            if (Objects.equals(volExistant.getNumeroVol(), vol.getNumeroVol())) {
                throw new IllegalArgumentException("Ce vol existe déjà dans le planning.");
            }
        }
    }

    public List<Vol> getVols() {
        return new ArrayList<>(vols);
    }
}

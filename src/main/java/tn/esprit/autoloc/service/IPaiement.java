package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Paiement;

import java.util.List;

public interface IPaiement {
    Paiement findById(Long id);
    List<Paiement> findAll();
}

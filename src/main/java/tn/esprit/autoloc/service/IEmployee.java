package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Employe;

import java.util.List;

public interface IEmployee {
    Employe create(Employe employe);
    Employe findById(Long id);
    List<Employe> findAll();
    Employe update(Long id, Employe employe);
    void deleteById(Long id);
    Employe affecterEmploye(Long idEmploye, Long idAgence);
    Employe desaffecterEmploye(Long idEmploye);
}

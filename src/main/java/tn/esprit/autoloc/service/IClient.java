package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;

import java.util.List;
import java.util.Set;

public interface IClient {
    Client ajouterClient(Client cl);
    void supprimer(long idClient);
    List<Client> recupererClients();
    Set<Client> findClients();
    Client recupererClientById(long idClient);
    Client modifierClient(long idClient);
}

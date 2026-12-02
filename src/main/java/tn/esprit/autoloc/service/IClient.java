package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;
import java.util.Set;

public interface IClient {
    Client ajouterClient(Client cl);
    void supprimer(long idClient);
    List<Client> recupererClients();
    Set<Client> findClients();
    Client recupererClientById(long idClient);
    Client modifierClient(long idClient);
    ClientResponseDto ajouterClient(ClientRequestDto clientRequestDto);
    ClientResponseDto getClientById(Long id);

}

package tn.esprit.autoloc.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientMapper;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClient{
    private final ClientRepository clientRepo;
    private final IClientMapper clientMapper;

    @Override
    public Client ajouterClient(Client cl) {
        return clientRepo.save(cl);
    }

    @Override
    public void supprimer(long idClient) {
        clientRepo.deleteById(idClient);
    }

    @Override
    public List<Client> recupererClients() {
        return clientRepo.findAll();
    }

    @Override
    public Set<Client> findClients() {
        return new HashSet<>(clientRepo.findAll());
    }

    @Override
    public Client recupererClientById(long idClient) {
        return clientRepo.findById(idClient).orElseThrow(null);
    }

    @Override
    public Client modifierClient(long idClient) {
        return clientRepo.findById(idClient).orElseThrow(null);
    }


    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto){
        Client client = clientMapper.toEntity(dto);
        Client saved = clientRepo.save(client);
        return clientMapper.toDto(saved);
    }
    @Override
    public ClientResponseDto getClientById(Long id) {
        Client client = clientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable : " + id));
        return clientMapper.toDto(client);
    }

}

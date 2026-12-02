package tn.esprit.autoloc.web.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.service.IClient;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;

@RestController
@RequestMapping("/Client")
@RequiredArgsConstructor
public class ClientController {
    private final IClient iClient;

    @PostMapping("/AddClient")
    public Client ajouterClient(@RequestBody Client client){
        return iClient.ajouterClient(client);
    }
    @GetMapping("/GetAll")
    public List<Client> getAllClients(){
        return iClient.recupererClients();
    }
    @GetMapping("/GetClient/{idClient}")
    public Client getClientById(@PathVariable("idClient") long idClient){
        return iClient.recupererClientById(idClient);
    }

    @DeleteMapping("/DeleteClient/{idClient}")
    public void deleteClient(@RequestParam("idClient") long idClient){
        iClient.supprimer(idClient);
    }

    /*@PutMapping("/updateClient")
    public Client updateClient(@RequestBody Client client){
        return iClient.modifierClient(idClient);
    }*/
    @PostMapping("/mapp")
    public ClientResponseDto ajouter(@Valid @RequestBody ClientRequestDto dto) {
        return iClient.ajouterClient(dto);
    }

    @GetMapping("/{id}")
    public ClientResponseDto getById(@PathVariable Long id) {
        return iClient.getClientById(id);
    }

}

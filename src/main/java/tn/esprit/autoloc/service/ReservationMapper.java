package tn.esprit.autoloc.service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponsseDto;

import java.util.List;

@Mapper(componentModel = "spring")

public interface ReservationMapper {
    @Mapping(source = "idReservation",     target = "idReservation")  // adaptez à l'id réel
    @Mapping(source = "client.nom",        target = "nomClient")
    @Mapping(source = "client.prenom",     target = "prenomClient")
    @Mapping(source = "vehicule.marque",   target = "marque")
    @Mapping(source = "vehicule.modele",   target = "modele")
    @Mapping(source = "vehicule.immatriculation", target = "immatriculation")
    ReservationResponsseDto toDto(Reservation reservation);

    List<ReservationResponsseDto> toDtoList(List<Reservation> reservations);
}

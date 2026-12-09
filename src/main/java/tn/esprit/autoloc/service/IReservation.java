package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationResponsseDto;

import java.time.LocalDate;
import java.util.List;

public interface IReservation {
    Reservation create(Reservation reservation);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation reservation);
    void deleteById(Long id);
    List<ReservationResponsseDto> getAllReservations();
    List<ReservationResponsseDto> getReservationsByClient(Long idClient);

    List<Reservation> getByDateDebutApres(LocalDate date);

    List<Object[]> countReservationsByClient();
}

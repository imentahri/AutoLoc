package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ResrvationRepository extends JpaRepository<Reservation,Long> {
    List<Reservation> findByClient_IdClient(Long idClient);
    List<Reservation> findByDateDebutAfter(LocalDate date);                      // 14


    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r " +
           "GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}

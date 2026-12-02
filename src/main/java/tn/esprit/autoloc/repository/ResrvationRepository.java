package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloc.domain.Reservation;

import java.util.List;

@Repository
public interface ResrvationRepository extends JpaRepository<Reservation,Long> {
    List<Reservation> findByClient_IdClient(Long idClient);
}

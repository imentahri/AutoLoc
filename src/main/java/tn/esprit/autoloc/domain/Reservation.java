package tn.esprit.autoloc.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@ToString
@NoArgsConstructor
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    @Column()
    private LocalDate dateDebut;

    @Column()
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column()
    private StatutReservation statut;

    @ManyToOne
    Vehicule vehicule;

    @ManyToOne
    Client client;

    @OneToOne(cascade = CascadeType.ALL)
    private Contrat contrat;
}

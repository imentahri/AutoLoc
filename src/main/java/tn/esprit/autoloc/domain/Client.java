package tn.esprit.autoloc.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@ToString
@NoArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;

    @Column()
    private String nom;

    @Column()
    private String prenom;

    @Column()
    private String email;

    @Column()
    private String telephone;

    @Column()
    private String numPermis;

    @Column()
    private LocalDate dateInscription;

    @OneToMany(mappedBy = "client")
    @JsonIgnore
    @ToString.Exclude    private Set<Reservation> reservations;
}

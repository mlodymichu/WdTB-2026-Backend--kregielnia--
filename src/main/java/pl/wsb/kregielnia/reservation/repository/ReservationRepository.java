package pl.wsb.kregielnia.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kregielnia.reservation.entity.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByClient_Imie(String imie);
}
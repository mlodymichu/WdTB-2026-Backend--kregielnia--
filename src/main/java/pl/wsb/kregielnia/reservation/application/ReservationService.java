package pl.wsb.kregielnia.reservation.application;

import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kregielnia.reservation.dto.AlleyLoadResponseDTO;
import pl.wsb.kregielnia.reservation.dto.ReservationResponseDTO;
import pl.wsb.kregielnia.reservation.repository.ReservationRepository;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Transactional(readOnly = true)
    public List<AlleyLoadResponseDTO> alleyLoad() {
        return reservationRepository.findMostReservedAlleys().stream()
                .map(row -> AlleyLoadResponseDTO.from(
                        row.getNumerAlejki(),
                        row.getNazwaToru(),
                        row.getLiczbaRezerwacji()
                ))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll().stream()
                .map(ReservationResponseDTO::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ReservationResponseDTO findById(Long id) {
        return reservationRepository.findById(id)
                .map(ReservationResponseDTO::from)
                .orElseThrow(() -> new NoSuchElementException("Nie znaleziono rezerwacji o id=" + id));
    }
}
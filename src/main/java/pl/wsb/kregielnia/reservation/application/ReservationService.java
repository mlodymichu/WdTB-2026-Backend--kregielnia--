package pl.wsb.kregielnia.reservation.application;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kregielnia.reservation.dto.AlleyLoadResponseDTO;
import pl.wsb.kregielnia.reservation.repository.ReservationRepository;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @Transactional(readOnly = true)
    public List<AlleyLoadResponseDTO> alleyLoad() {
        return reservationRepository.findAlleyLoad().stream()
                .map(row -> AlleyLoadResponseDTO.from(
                        row.getAlleyNumber(),
                        row.getAlleyName(),
                        row.getReservationCount()
                ))
                .toList();
    }
}
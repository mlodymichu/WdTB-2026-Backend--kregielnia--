package pl.wsb.kregielnia.reservation.web;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.kregielnia.reservation.application.ReservationService;
import pl.wsb.kregielnia.reservation.dto.AlleyLoadResponseDTO;
import pl.wsb.kregielnia.reservation.dto.ReservationResponseDTO;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/table-load")
    public List<AlleyLoadResponseDTO> tableLoad() {
        return reservationService.alleyLoad();
    }

    @GetMapping
    public List<ReservationResponseDTO> all() {
        return reservationService.findAll();
    }

    @GetMapping("/{id}")
    public ReservationResponseDTO byId(@PathVariable Long id) {
        return reservationService.findById(id);
    }
}
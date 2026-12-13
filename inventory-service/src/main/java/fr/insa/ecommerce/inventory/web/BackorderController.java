package fr.insa.ecommerce.inventory.web;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fr.insa.ecommerce.inventory.dto.BackorderResponse;
import fr.insa.ecommerce.inventory.service.BackorderService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/inventory/backorders")
@RequiredArgsConstructor
public class BackorderController {

    private final BackorderService backorderService;

    @GetMapping
    public List<BackorderResponse> waiting() {
        return backorderService.findWaiting();
    }

    @PostMapping("/process")
    public Map<String, Integer> process() {
        int fulfilled = backorderService.fulfilWaiting();
        int notified = backorderService.notifyOrders();
        return Map.of("fulfilled", fulfilled, "notified", notified);
    }
}

package fr.insa.ecommerce.inventory.service.impl;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import fr.insa.ecommerce.inventory.client.OrderClient;
import fr.insa.ecommerce.inventory.dto.BackorderResponse;
import fr.insa.ecommerce.inventory.entity.Backorder;
import fr.insa.ecommerce.inventory.entity.Product;
import fr.insa.ecommerce.inventory.enums.BackorderStatus;
import fr.insa.ecommerce.inventory.mapper.InventoryMapper;
import fr.insa.ecommerce.inventory.repository.BackorderRepository;
import fr.insa.ecommerce.inventory.repository.ProductRepository;
import fr.insa.ecommerce.inventory.service.BackorderService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BackorderServiceImpl implements BackorderService {

    private final BackorderRepository backorderRepository;
    private final ProductRepository productRepository;
    private final OrderClient orderClient;
    private final InventoryMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<BackorderResponse> findWaiting() {
        return backorderRepository.findByStatusOrderByIdAsc(BackorderStatus.WAITING).stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public int fulfilWaiting() {
        int done = 0;
        for (Backorder backorder : backorderRepository.findByStatusOrderByIdAsc(BackorderStatus.WAITING)) {
            Product product = productRepository.findById(backorder.getProductId()).orElse(null);
            if (product != null && product.getQuantity() >= backorder.getQuantity()) {
                product.setQuantity(product.getQuantity() - backorder.getQuantity());
                backorder.setStatus(BackorderStatus.FULFILLED);
                done++;
            }
        }
        return done;
    }

    @Override
    @Scheduled(fixedDelay = 30000)
    public int notifyOrders() {
        int done = 0;
        for (Backorder backorder : backorderRepository.findByStatusOrderByIdAsc(BackorderStatus.FULFILLED)) {
            try {
                orderClient.updateStatus(backorder.getOrderId(), "CONFIRMED");
                backorder.setStatus(BackorderStatus.NOTIFIED);
                backorderRepository.save(backorder);
                done++;
            } catch (Exception ignored) {
            }
        }
        return done;
    }
}

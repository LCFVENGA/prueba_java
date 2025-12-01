package com.example.riskassessment.adapters.outbound;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Ejemplo sencillo de adaptador outbound (persistencia en memoria) para ilustrar hexagonal.
 */
@Component
public class InMemoryRiskRepository {
    private final List<String> store = new ArrayList<>();
    private final AtomicLong id = new AtomicLong();

    public long save(String payload) {
        long i = id.incrementAndGet();
        store.add(i + ":" + payload);
        return i;
    }
}

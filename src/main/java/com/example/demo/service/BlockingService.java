package com.example.demo.service;


import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class BlockingService {

    private final MeterRegistry meterRegistry;

    public BlockingService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public String heavyTask() {
        long start = System.currentTimeMillis();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long duration = System.currentTimeMillis() - start;

        meterRegistry.timer("threadboost.blocking.latency")
                .record(duration, TimeUnit.MILLISECONDS);

        return "Blocking task completed in " + duration + " ms";
    }
}


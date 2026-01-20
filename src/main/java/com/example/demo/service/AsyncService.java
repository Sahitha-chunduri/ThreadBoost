package com.example.demo.service;


import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Service
public class AsyncService {

    private final MeterRegistry meterRegistry;

    public AsyncService(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    @Async("threadBoostExecutor")
    public CompletableFuture<Void> heavyTaskAsync() {
        long start = System.currentTimeMillis();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        long duration = System.currentTimeMillis() - start;

        meterRegistry.timer("threadboost.async.latency")
                     .record(duration, TimeUnit.MILLISECONDS);

        return CompletableFuture.completedFuture(null);
    }
    @Async("threadBoostExecutor")
    public void runAsyncTask() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}

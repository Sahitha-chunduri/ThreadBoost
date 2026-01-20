package com.example.demo.controller;


import com.example.demo.service.AsyncService;
import com.example.demo.service.BlockingService;
import com.example.demo.service.FileIOService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StopWatch;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
public class ThreadBoostController {

    private final BlockingService blockingService;
    private final AsyncService asyncService;
    private final FileIOService fileIOService;

    @GetMapping("/blocking")
    public String blocking() {
        StopWatch watch = new StopWatch();
        watch.start();

        String result = blockingService.heavyTask();

        watch.stop();
        return result + " | Time: " + watch.getTotalTimeMillis() + " ms";
    }

    @GetMapping("/non-blocking")
    public String nonBlocking() {
        asyncService.heavyTaskAsync();
        return "Accepted (processing async)";
    }



    @GetMapping("/file/blocking")
    public String fileBlocking() throws Exception {
        StopWatch watch = new StopWatch();
        watch.start();

        String result = fileIOService.writeBlocking();

        watch.stop();
        return result + " | Time: " + watch.getTotalTimeMillis() + " ms";
    }

    @GetMapping("/file/async")
    public CompletableFuture<String> fileAsync() throws Exception {
        StopWatch watch = new StopWatch();
        watch.start();

        return fileIOService.writeAsync()
                .thenApply(result -> {
                    watch.stop();
                    return result + " | Time: " + watch.getTotalTimeMillis() + " ms";
                });
    }
}

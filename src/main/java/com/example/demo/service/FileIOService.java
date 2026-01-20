package com.example.demo.service;


import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.nio.file.*;
import java.util.concurrent.CompletableFuture;

@Service
public class FileIOService {

    private static final Path FILE_PATH = Paths.get("threadboost-log.txt");

    // Blocking
    public String writeBlocking() throws Exception {
        Files.writeString(
                FILE_PATH,
                "Blocking write\n",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
        return "Blocking file write done";
    }

    // Async
    @Async("threadBoostExecutor")
    public CompletableFuture<String> writeAsync() throws Exception {
        Files.writeString(
                FILE_PATH,
                "Async write\n",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
        return CompletableFuture.completedFuture("Async file write done");
    }
}

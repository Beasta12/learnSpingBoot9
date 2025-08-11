package programmer_zaman_now.async;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.scheduling.annotation.Async;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@SpringBootTest
@Slf4j
public class HelloAsyncTest {

    @Autowired
    private HelloAsync helloAsync;

    @Test
    void hello() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            helloAsync.hello();
        }
            log.info("After call hello()");

        Thread.sleep(Duration.ofSeconds(10));
    }

    @Test
    void helloName() throws ExecutionException, InterruptedException {
        Future<String> future = helloAsync.hello("Eko");
        log.info("After call hello(Eko)");

        String response = future.get();
        log.info(response);
    }
}

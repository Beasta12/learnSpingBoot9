package programmer_zaman_now.async;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;

@SpringBootTest
@Slf4j
public class JobTest {

    @Autowired
    private Job job;

    @Test
    void job() throws InterruptedException {

        Thread.sleep(Duration.ofSeconds(5));
        Assertions.assertEquals(3L, job.getValue());
    }
}

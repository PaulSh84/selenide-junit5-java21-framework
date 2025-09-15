package home.paulus;

import home.paulus.extensions.params.Env;
import home.paulus.extensions.params.RunMode;
import home.paulus.extensions.params.SystemParameterResolver;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ExtendWith(SystemParameterResolver.class)
public class BaseTest {

   private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    @BeforeAll
    public static void setUp(@Env String env, @RunMode String runMode) {
        log.info("Running against test env: {}", env);
        log.info("Run mode is set to: {}", runMode);
    }
}

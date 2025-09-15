package home.paulus.extensions.params;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;
import org.junit.jupiter.api.extension.ParameterResolver;

import static java.lang.System.getProperty;

public class SystemParameterResolver implements ParameterResolver {

    private static final String DEFAULT_ENV = "qa";
    private static final String DEFAULT_RUN_MODE = "local";

    public enum ExecutionMode {
        LOCAL, REMOTE;

        public static ExecutionMode from(String raw) {
            if (raw == null || raw.trim().isEmpty()) {
                return LOCAL;
            }
            try {
                return valueOf(raw.toUpperCase());
            } catch (IllegalArgumentException e) {
                return LOCAL;
            }
        }
    }

    public enum TestEnvironment {
        DEV, QA, UAT;

        public static TestEnvironment from(String raw) {
            if (raw == null || raw.trim().isEmpty()) {
                return QA;
            }
            try {
                return valueOf(raw.toUpperCase());
            } catch (IllegalArgumentException e) {
                return QA;
            }
        }
    }

    @Override
    public boolean supportsParameter(ParameterContext ctx, ExtensionContext ext) throws ParameterResolutionException {
        Class<?> type = ctx.getParameter().getType();
        return (ctx.isAnnotated(Env.class) && (type.equals(String.class) || type.equals(TestEnvironment.class)))
                || (ctx.isAnnotated(RunMode.class) && (type.equals(String.class) || type.equals(ExecutionMode.class)));
    }

    @Override
    public Object resolveParameter(ParameterContext context, ExtensionContext ext) throws ParameterResolutionException {
        Class<?> type = context.getParameter().getType();

        if (context.isAnnotated(Env.class)) {
            TestEnvironment env = TestEnvironment.from(getProperty("env", DEFAULT_ENV));
            if (type.equals(TestEnvironment.class)) {
                return env;
            }
            return env.name().toLowerCase();
        }

        if (context.isAnnotated(RunMode.class)) {
            ExecutionMode runMode = ExecutionMode.from(getProperty("runMode", DEFAULT_RUN_MODE));
            if (type.equals(ExecutionMode.class)) {
                return runMode;
            }
            return runMode.name().toLowerCase();
        }

        throw new ParameterResolutionException("Unsupported parameter - " + context.getParameter());
    }
}
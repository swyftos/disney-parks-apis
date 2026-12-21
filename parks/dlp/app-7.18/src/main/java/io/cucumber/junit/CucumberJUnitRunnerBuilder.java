package io.cucumber.junit;

import org.junit.runner.Runner;
import org.junit.runners.model.InitializationError;
import org.junit.runners.model.RunnerBuilder;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class CucumberJUnitRunnerBuilder extends RunnerBuilder {
    public Runner runnerForClass(Class<?> cls) throws InitializationError {
        if (cls.equals(getClass())) {
            return new CucumberJUnitRunner(cls);
        }
        return null;
    }
}

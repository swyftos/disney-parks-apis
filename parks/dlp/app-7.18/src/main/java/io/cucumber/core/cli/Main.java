package io.cucumber.core.cli;

import cucumber.runtime.Env;
import cucumber.runtime.Runtime;
import cucumber.runtime.io.MultiLoader;
import io.cucumber.core.options.CommandlineOptionsParser;
import io.cucumber.core.options.EnvironmentOptionsParser;
import io.cucumber.core.options.RuntimeOptions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Main {
    public static void main(String[] strArr) {
        System.exit(run(strArr, Thread.currentThread().getContextClassLoader()));
    }

    public static byte run(String[] strArr, ClassLoader classLoader) {
        MultiLoader multiLoader = new MultiLoader(classLoader);
        RuntimeOptions runtimeOptionsBuild = new CommandlineOptionsParser(multiLoader).parse(strArr).addDefaultFormatterIfNotPresent().addDefaultSummaryPrinterIfNotPresent().build();
        new EnvironmentOptionsParser(multiLoader).parse(Env.INSTANCE).build(runtimeOptionsBuild);
        Runtime runtimeBuild = Runtime.builder().withRuntimeOptions(runtimeOptionsBuild).withClassLoader(classLoader).build();
        runtimeBuild.run();
        return runtimeBuild.exitStatus();
    }
}

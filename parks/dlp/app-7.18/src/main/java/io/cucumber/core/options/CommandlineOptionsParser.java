package io.cucumber.core.options;

import cucumber.runtime.io.MultiLoader;
import cucumber.runtime.io.ResourceLoader;
import io.cucumber.core.model.RerunLoader;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class CommandlineOptionsParser {
    private final ResourceLoader resourceLoader;

    public CommandlineOptionsParser() {
        this(new MultiLoader(CommandlineOptionsParser.class.getClassLoader()));
    }

    public CommandlineOptionsParser(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    public RuntimeOptionsBuilder parse(List<String> list) {
        return new RuntimeOptionsParser(new RerunLoader(this.resourceLoader)).parse(list);
    }

    public RuntimeOptionsBuilder parse(String... strArr) {
        return parse(Arrays.asList(strArr));
    }
}

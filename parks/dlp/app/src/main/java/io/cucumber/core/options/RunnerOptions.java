package io.cucumber.core.options;

import cucumber.api.SnippetType;
import java.net.URI;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public interface RunnerOptions {
    List<URI> getGlue();

    SnippetType getSnippetType();

    boolean isDryRun();
}

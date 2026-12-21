package io.cucumber.core.options;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public interface FilterOptions {
    int getLimitCount();

    Map<URI, Set<Integer>> getLineFilters();

    List<Pattern> getNameFilters();

    List<String> getTagFilters();
}

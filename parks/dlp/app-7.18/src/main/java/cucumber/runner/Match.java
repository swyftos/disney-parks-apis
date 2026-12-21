package cucumber.runner;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
class Match {
    public static final Match UNDEFINED = new Match(Collections.emptyList(), null);
    private final List arguments;
    private final String location;

    Match(List list, String str) {
        Objects.requireNonNull(list, "argument may not be null");
        this.arguments = list;
        this.location = str;
    }

    public List getArguments() {
        return this.arguments;
    }

    public String getLocation() {
        return this.location;
    }
}

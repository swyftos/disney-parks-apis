package gherkin.pickles;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class PickleStep {
    private final List arguments;
    private final List locations;
    private final String text;

    public PickleStep(String str, List<Argument> list, List<PickleLocation> list2) {
        this.text = str;
        this.arguments = Collections.unmodifiableList(list);
        this.locations = Collections.unmodifiableList(list2);
    }

    public String getText() {
        return this.text;
    }

    public List<PickleLocation> getLocations() {
        return this.locations;
    }

    public List<Argument> getArgument() {
        return this.arguments;
    }
}

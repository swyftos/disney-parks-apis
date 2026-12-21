package gherkin.ast;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class ScenarioOutline extends ScenarioDefinition {
    private final List examples;
    private final List tags;

    public ScenarioOutline(List<Tag> list, Location location, String str, String str2, String str3, List<Step> list2, List<Examples> list3) {
        super(location, str, str2, str3, list2);
        this.tags = Collections.unmodifiableList(list);
        this.examples = Collections.unmodifiableList(list3);
    }

    public List<Tag> getTags() {
        return this.tags;
    }

    public List<Examples> getExamples() {
        return this.examples;
    }
}

package gherkin.ast;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Scenario extends ScenarioDefinition {
    private final List tags;

    public Scenario(List<Tag> list, Location location, String str, String str2, String str3, List<Step> list2) {
        super(location, str, str2, str3, list2);
        this.tags = Collections.unmodifiableList(list);
    }

    public List<Tag> getTags() {
        return this.tags;
    }
}

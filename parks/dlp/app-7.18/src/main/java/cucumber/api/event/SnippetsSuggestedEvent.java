package cucumber.api.event;

import gherkin.pickles.PickleLocation;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class SnippetsSuggestedEvent extends TimeStampedEvent {
    public final List<String> snippets;
    public final List<PickleLocation> stepLocations;
    public final String uri;

    @Override // cucumber.api.event.TimeStampedEvent, cucumber.api.event.Event
    public /* bridge */ /* synthetic */ Long getTimeStamp() {
        return super.getTimeStamp();
    }

    @Override // cucumber.api.event.TimeStampedEvent
    public /* bridge */ /* synthetic */ long getTimeStampMillis() {
        return super.getTimeStampMillis();
    }

    @Deprecated
    public SnippetsSuggestedEvent(Long l, String str, List<PickleLocation> list, List<String> list2) {
        this(l, 0L, str, list, list2);
    }

    public SnippetsSuggestedEvent(Long l, long j, String str, List<PickleLocation> list, List<String> list2) {
        super(l, Long.valueOf(j));
        this.uri = str;
        this.stepLocations = list;
        this.snippets = Collections.unmodifiableList(list2);
    }
}

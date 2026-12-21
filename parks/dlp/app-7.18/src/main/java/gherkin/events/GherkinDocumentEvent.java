package gherkin.events;

import gherkin.ast.GherkinDocument;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class GherkinDocumentEvent implements CucumberEvent {
    public final GherkinDocument document;
    private final String type = "gherkin-document";
    public final String uri;

    public GherkinDocumentEvent(String str, GherkinDocument gherkinDocument) {
        this.uri = str;
        this.document = gherkinDocument;
    }
}

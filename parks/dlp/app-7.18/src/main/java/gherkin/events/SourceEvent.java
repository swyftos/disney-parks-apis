package gherkin.events;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class SourceEvent implements CucumberEvent {
    public final String data;
    public final String uri;
    private final String type = "source";
    private final Media media = new Media();

    public static class Media {
        private final String encoding = "utf-8";
        private final String type = "text/x.cucumber.gherkin+plain";
    }

    public SourceEvent(String str, String str2) {
        this.uri = str;
        this.data = str2;
    }
}

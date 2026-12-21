package gherkin.pickles;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class PickleString implements Argument {
    private final String content;
    private final String contentType;
    private final PickleLocation location;

    public PickleString(PickleLocation pickleLocation, String str, String str2) {
        this.location = pickleLocation;
        this.content = str;
        this.contentType = str2;
    }

    public PickleString(PickleLocation pickleLocation, String str) {
        this(pickleLocation, str, null);
    }

    @Override // gherkin.pickles.Argument
    public PickleLocation getLocation() {
        return this.location;
    }

    public String getContent() {
        return this.content;
    }

    public String getContentType() {
        return this.contentType;
    }
}

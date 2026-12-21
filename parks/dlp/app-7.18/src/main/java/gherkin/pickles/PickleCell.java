package gherkin.pickles;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class PickleCell {
    private final PickleLocation location;
    private final String value;

    public PickleCell(PickleLocation pickleLocation, String str) {
        this.location = pickleLocation;
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }

    public PickleLocation getLocation() {
        return this.location;
    }
}

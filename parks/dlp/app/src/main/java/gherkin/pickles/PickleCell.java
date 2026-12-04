package gherkin.pickles;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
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

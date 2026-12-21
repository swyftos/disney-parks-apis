package cucumber.runtime.formatter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class MonochromeFormats implements Formats {
    private static final Format FORMAT = new Format() { // from class: cucumber.runtime.formatter.MonochromeFormats.1
        @Override // cucumber.runtime.formatter.Format
        public String text(String str) {
            return str;
        }
    };

    MonochromeFormats() {
    }

    @Override // cucumber.runtime.formatter.Formats
    public Format get(String str) {
        return FORMAT;
    }

    @Override // cucumber.runtime.formatter.Formats
    public String up(int i) {
        return "";
    }
}

package gherkin;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
public class SymbolCounter {
    public static int countSymbols(String str) {
        return str.codePointCount(0, str.length());
    }
}

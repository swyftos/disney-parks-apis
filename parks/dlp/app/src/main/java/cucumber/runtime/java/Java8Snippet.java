package cucumber.runtime.java;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
final class Java8Snippet extends AbstractJavaSnippet {
    Java8Snippet() {
    }

    @Override // cucumber.runtime.snippets.Snippet
    public String template() {
        return "{0}(\"{1}\", ({3}) -> '{'\n    // {4}\n{5}    throw new cucumber.api.PendingException();\n'}');\n";
    }
}

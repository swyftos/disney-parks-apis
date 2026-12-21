package cucumber.runtime.java;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
final class Java8Snippet extends AbstractJavaSnippet {
    Java8Snippet() {
    }

    @Override // cucumber.runtime.snippets.Snippet
    public String template() {
        return "{0}(\"{1}\", ({3}) -> '{'\n    // {4}\n{5}    throw new cucumber.api.PendingException();\n'}');\n";
    }
}

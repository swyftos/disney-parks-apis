package io.cucumber.stepexpression;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public final class DocStringArgument implements Argument {
    private final String argument;
    private final DocStringTransformer docStringType;

    DocStringArgument(DocStringTransformer docStringTransformer, String str) {
        this.docStringType = docStringTransformer;
        this.argument = str;
    }

    @Override // io.cucumber.stepexpression.Argument
    public Object getValue() {
        return this.docStringType.transform(this.argument);
    }

    public String toString() {
        return "DocString: " + this.argument;
    }
}

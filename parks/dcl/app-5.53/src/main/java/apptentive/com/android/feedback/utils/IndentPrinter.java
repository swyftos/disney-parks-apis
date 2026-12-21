package apptentive.com.android.feedback.utils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class IndentPrinter {
    private static final String INDENT = "  ";
    private final StringBuilder indentBuffer = new StringBuilder();

    protected abstract void printInternal(String str);

    public IndentPrinter print(String str) {
        printInternal(((Object) this.indentBuffer) + str);
        return this;
    }

    public IndentPrinter startBlock() {
        this.indentBuffer.append(INDENT);
        return this;
    }

    public IndentPrinter endBlock() {
        if (this.indentBuffer.length() >= 2) {
            StringBuilder sb = this.indentBuffer;
            sb.setLength(sb.length() - 2);
        }
        return this;
    }
}

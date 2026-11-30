package apptentive.com.android.feedback.utils;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public abstract class IndentPrinter {
    private static final String INDENT = "  ";
    private final StringBuilder indentBuffer = new StringBuilder();

    public IndentPrinter endBlock() {
        if (this.indentBuffer.length() >= 2) {
            StringBuilder sb2 = this.indentBuffer;
            sb2.setLength(sb2.length() - 2);
        }
        return this;
    }

    public IndentPrinter print(String str) {
        printInternal(((Object) this.indentBuffer) + str);
        return this;
    }

    protected abstract void printInternal(String str);

    public IndentPrinter startBlock() {
        this.indentBuffer.append(INDENT);
        return this;
    }
}

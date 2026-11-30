package apptentive.com.android.feedback.utils;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class IndentBufferedPrinter extends IndentPrinter {
    private final StringBuilder buffer = new StringBuilder();

    @Override // apptentive.com.android.feedback.utils.IndentPrinter
    protected void printInternal(String str) {
        if (this.buffer.length() > 0) {
            this.buffer.append('\n');
        }
        this.buffer.append(str);
    }

    public String toString() {
        return this.buffer.toString();
    }
}

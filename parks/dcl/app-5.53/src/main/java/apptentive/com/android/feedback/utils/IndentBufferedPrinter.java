package apptentive.com.android.feedback.utils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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

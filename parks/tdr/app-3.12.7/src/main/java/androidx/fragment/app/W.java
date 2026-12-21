package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: LogWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class W extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f18801b = new StringBuilder(128);

    W(String str) {
        this.f18800a = str;
    }

    private void a() {
        if (this.f18801b.length() > 0) {
            Log.d(this.f18800a, this.f18801b.toString());
            StringBuilder sb2 = this.f18801b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                a();
            } else {
                this.f18801b.append(c10);
            }
        }
    }
}

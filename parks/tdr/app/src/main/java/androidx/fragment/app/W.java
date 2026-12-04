package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: LogWriter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class W extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f9449b = new StringBuilder(128);

    W(String str) {
        this.f9448a = str;
    }

    private void a() {
        if (this.f9449b.length() > 0) {
            Log.d(this.f9448a, this.f9449b.toString());
            StringBuilder sb = this.f9449b;
            sb.delete(0, sb.length());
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
    public void write(char[] cArr, int i5, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            char c5 = cArr[i5 + i7];
            if (c5 == '\n') {
                a();
            } else {
                this.f9449b.append(c5);
            }
        }
    }
}

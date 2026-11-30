package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class s0 extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f8327b = new StringBuilder(128);

    s0(String str) {
        this.f8326a = str;
    }

    private void a() {
        if (this.f8327b.length() > 0) {
            this.f8327b.toString();
            StringBuilder sb = this.f8327b;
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
    public void write(char[] cArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            char c7 = cArr[i6 + i8];
            if (c7 == '\n') {
                a();
            } else {
                this.f8327b.append(c7);
            }
        }
    }
}

package d6;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
final class q extends BufferedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11983a;

    public q(OutputStream outputStream) {
        super(outputStream);
    }

    public void a(OutputStream outputStream) {
        com.google.common.base.p.y(this.f11983a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f11983a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f11983a = true;
        flush();
        th = null;
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        if (th != null) {
            t0.t1(th);
        }
    }

    public q(OutputStream outputStream, int i6) {
        super(outputStream, i6);
    }
}

package bo0;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e extends OutputStream {
    private static final ao0.d<e, OutputStream> f = new ao0.d() { // from class: bo0.d
        @Override // ao0.d
        public final Object apply(Object obj) {
            return b.a;
        }
    };
    private final int a;
    private final ao0.c<e> b;
    private final ao0.d<e, OutputStream> c;
    private long d;
    private boolean e;

    public e(int i, ao0.c<e> cVar, ao0.d<e, OutputStream> dVar) {
        this.a = i < 0 ? 0 : i;
        this.b = cVar == null ? ao0.c.b() : cVar;
        this.c = dVar == null ? f : dVar;
    }

    protected void b(int i) throws IOException {
        if (this.e || this.d + ((long) i) <= this.a) {
            return;
        }
        this.e = true;
        k();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
        } catch (IOException unused) {
        }
        i().close();
    }

    protected OutputStream f() throws IOException {
        return this.c.apply(this);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        i().flush();
    }

    @Deprecated
    protected OutputStream i() throws IOException {
        return f();
    }

    protected void k() throws IOException {
        this.b.accept(this);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        b(bArr.length);
        i().write(bArr);
        this.d += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        b(i2);
        i().write(bArr, i, i2);
        this.d += (long) i2;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        b(1);
        i().write(i);
        this.d++;
    }
}

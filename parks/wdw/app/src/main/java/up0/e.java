package up0;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class e extends OutputStream {
    private static final tp0.d<e, OutputStream> f = new tp0.d() { // from class: up0.d
        @Override // tp0.d
        public final Object apply(Object obj) {
            return b.a;
        }
    };
    private final int a;
    private final tp0.c<e> b;
    private final tp0.d<e, OutputStream> c;
    private long d;
    private boolean e;

    public e(int i, tp0.c<e> cVar, tp0.d<e, OutputStream> dVar) {
        this.a = i < 0 ? 0 : i;
        this.b = cVar == null ? tp0.c.b() : cVar;
        this.c = dVar == null ? f : dVar;
    }

    protected void E() throws IOException {
        this.b.accept(this);
    }

    protected void b(int i) throws IOException {
        if (this.e || this.d + ((long) i) <= this.a) {
            return;
        }
        this.e = true;
        E();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
        } catch (IOException unused) {
        }
        q().close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        q().flush();
    }

    protected OutputStream n() throws IOException {
        return this.c.apply(this);
    }

    @Deprecated
    protected OutputStream q() throws IOException {
        return n();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        b(bArr.length);
        q().write(bArr);
        this.d += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        b(i2);
        q().write(bArr, i, i2);
        this.d += (long) i2;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        b(1);
        q().write(i);
        this.d++;
    }
}

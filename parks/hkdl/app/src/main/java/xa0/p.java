package xa0;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class p extends o {
    private final o a;
    private final long b;
    private final long c;

    public p(o oVar, long j, long j2) {
        this.a = oVar;
        long jI = i(j);
        this.b = jI;
        this.c = i(jI + j2);
    }

    private final long i(long j) {
        if (j < 0) {
            return 0L;
        }
        return j > this.a.a() ? this.a.a() : j;
    }

    @Override // xa0.o
    public final long a() {
        return this.c - this.b;
    }

    @Override // xa0.o
    protected final InputStream b(long j, long j2) throws IOException {
        long jI = i(this.b);
        return this.a.b(jI, i(j2 + jI) - jI);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }
}

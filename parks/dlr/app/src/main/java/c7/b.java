package c7;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes13.dex */
public abstract class b implements o {
    private final long b;
    private final long c;
    private long d;

    public b(long j, long j2) {
        this.b = j;
        this.c = j2;
        d();
    }

    protected final void a() {
        long j = this.d;
        if (j < this.b || j > this.c) {
            throw new NoSuchElementException();
        }
    }

    protected final long b() {
        return this.d;
    }

    public boolean c() {
        return this.d > this.c;
    }

    public void d() {
        this.d = this.b - 1;
    }

    @Override // c7.o
    public boolean next() {
        this.d++;
        return !c();
    }
}

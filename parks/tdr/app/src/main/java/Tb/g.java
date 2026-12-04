package Tb;

import bc.j;

/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public abstract class g<T> implements d<T>, h {
    private final j a;
    private final g<?> b;
    private e c;
    private long d;

    protected g() {
        this(null, false);
    }

    private void g(long j) {
        long j2 = this.d;
        if (j2 == Long.MIN_VALUE) {
            this.d = j;
            return;
        }
        long j3 = j2 + j;
        if (j3 < 0) {
            this.d = Long.MAX_VALUE;
        } else {
            this.d = j3;
        }
    }

    @Override // Tb.h
    public final boolean b() {
        return this.a.b();
    }

    @Override // Tb.h
    public final void d() {
        this.a.d();
    }

    public final void f(h hVar) {
        this.a.a(hVar);
    }

    protected final void i(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j);
        }
        synchronized (this) {
            e eVar = this.c;
            if (eVar != null) {
                eVar.f(j);
            } else {
                g(j);
            }
        }
    }

    public void j(e eVar) {
        long j;
        g<?> gVar;
        boolean z;
        synchronized (this) {
            j = this.d;
            this.c = eVar;
            gVar = this.b;
            z = gVar != null && j == Long.MIN_VALUE;
        }
        if (z) {
            gVar.j(eVar);
        } else if (j == Long.MIN_VALUE) {
            eVar.f(Long.MAX_VALUE);
        } else {
            eVar.f(j);
        }
    }

    protected g(g<?> gVar) {
        this(gVar, true);
    }

    protected g(g<?> gVar, boolean z) {
        this.d = Long.MIN_VALUE;
        this.b = gVar;
        this.a = (!z || gVar == null) ? new j() : gVar.a;
    }

    public void h() {
    }
}

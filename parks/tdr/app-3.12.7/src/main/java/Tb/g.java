package Tb;

import bc.j;

/* JADX INFO: compiled from: Subscriber.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public abstract class g<T> implements d<T>, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f11450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<?> f11451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f11452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f11453d;

    protected g() {
        this(null, false);
    }

    private void g(long j10) {
        long j11 = this.f11453d;
        if (j11 == Long.MIN_VALUE) {
            this.f11453d = j10;
            return;
        }
        long j12 = j11 + j10;
        if (j12 < 0) {
            this.f11453d = Long.MAX_VALUE;
        } else {
            this.f11453d = j12;
        }
    }

    @Override // Tb.h
    public final boolean b() {
        return this.f11450a.b();
    }

    @Override // Tb.h
    public final void d() {
        this.f11450a.d();
    }

    public final void f(h hVar) {
        this.f11450a.a(hVar);
    }

    protected final void i(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j10);
        }
        synchronized (this) {
            e eVar = this.f11452c;
            if (eVar != null) {
                eVar.f(j10);
            } else {
                g(j10);
            }
        }
    }

    public void j(e eVar) {
        long j10;
        g<?> gVar;
        boolean z10;
        synchronized (this) {
            j10 = this.f11453d;
            this.f11452c = eVar;
            gVar = this.f11451b;
            z10 = gVar != null && j10 == Long.MIN_VALUE;
        }
        if (z10) {
            gVar.j(eVar);
        } else if (j10 == Long.MIN_VALUE) {
            eVar.f(Long.MAX_VALUE);
        } else {
            eVar.f(j10);
        }
    }

    protected g(g<?> gVar) {
        this(gVar, true);
    }

    protected g(g<?> gVar, boolean z10) {
        this.f11453d = Long.MIN_VALUE;
        this.f11451b = gVar;
        this.f11450a = (!z10 || gVar == null) ? new j() : gVar.f11450a;
    }

    public void h() {
    }
}

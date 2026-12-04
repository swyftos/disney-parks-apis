package R0;

import K0.z;
import N0.G;
import N0.InterfaceC0576c;

/* JADX INFO: compiled from: StandaloneMediaClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0576c f3825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z f3829e = z.f2222d;

    public s(InterfaceC0576c interfaceC0576c) {
        this.f3825a = interfaceC0576c;
    }

    @Override // R0.o
    public long L() {
        long j5 = this.f3827c;
        if (!this.f3826b) {
            return j5;
        }
        long jC = this.f3825a.c() - this.f3828d;
        z zVar = this.f3829e;
        return j5 + (zVar.f2225a == 1.0f ? G.L0(jC) : zVar.a(jC));
    }

    public void a(long j5) {
        this.f3827c = j5;
        if (this.f3826b) {
            this.f3828d = this.f3825a.c();
        }
    }

    public void b() {
        if (this.f3826b) {
            return;
        }
        this.f3828d = this.f3825a.c();
        this.f3826b = true;
    }

    public void c() {
        if (this.f3826b) {
            a(L());
            this.f3826b = false;
        }
    }

    @Override // R0.o
    public z o() {
        return this.f3829e;
    }

    @Override // R0.o
    public void z(z zVar) {
        if (this.f3826b) {
            a(L());
        }
        this.f3829e = zVar;
    }
}

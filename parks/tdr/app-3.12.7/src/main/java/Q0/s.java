package Q0;

import J0.z;
import M0.G;
import M0.InterfaceC1468c;

/* JADX INFO: compiled from: StandaloneMediaClock.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1468c f10038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z f10042e = z.f3777d;

    public s(InterfaceC1468c interfaceC1468c) {
        this.f10038a = interfaceC1468c;
    }

    @Override // Q0.o
    public long M() {
        long j10 = this.f10040c;
        if (!this.f10039b) {
            return j10;
        }
        long jC = this.f10038a.c() - this.f10041d;
        z zVar = this.f10042e;
        return j10 + (zVar.f3780a == 1.0f ? G.L0(jC) : zVar.a(jC));
    }

    public void a(long j10) {
        this.f10040c = j10;
        if (this.f10039b) {
            this.f10041d = this.f10038a.c();
        }
    }

    public void b() {
        if (this.f10039b) {
            return;
        }
        this.f10041d = this.f10038a.c();
        this.f10039b = true;
    }

    public void c() {
        if (this.f10039b) {
            a(M());
            this.f10039b = false;
        }
    }

    @Override // Q0.o
    public void n(z zVar) {
        if (this.f10039b) {
            a(M());
        }
        this.f10042e = zVar;
    }

    @Override // Q0.o
    public z p() {
        return this.f10042e;
    }
}

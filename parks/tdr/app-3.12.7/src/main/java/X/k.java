package X;

import java.util.HashSet;

/* JADX INFO: compiled from: VirtualLayout.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k extends i {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f13000N0 = 0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f13001O0 = 0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f13002P0 = 0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f13003Q0 = 0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int f13004R0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private int f13005S0 = 0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private int f13006T0 = 0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private int f13007U0 = 0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private boolean f13008V0 = false;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private int f13009W0 = 0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private int f13010X0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    protected Y.b.a f13011Y0 = new Y.b.a();

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    Y.b.InterfaceC0151b f13012Z0 = null;

    @Override // X.i, X.h
    public void a(f fVar) {
        q1();
    }

    public void q1() {
        for (int i10 = 0; i10 < this.f12998M0; i10++) {
            e eVar = this.f12997L0[i10];
            if (eVar != null) {
                eVar.R0(true);
            }
        }
    }

    public boolean r1(HashSet<e> hashSet) {
        for (int i10 = 0; i10 < this.f12998M0; i10++) {
            if (hashSet.contains(this.f12997L0[i10])) {
                return true;
            }
        }
        return false;
    }

    public boolean s1() {
        return this.f13008V0;
    }
}

package X;

import java.util.HashSet;

/* JADX INFO: compiled from: VirtualLayout.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k extends i {

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    private int f4918N0 = 0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    private int f4919O0 = 0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    private int f4920P0 = 0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    private int f4921Q0 = 0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    private int f4922R0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    private int f4923S0 = 0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    private int f4924T0 = 0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    private int f4925U0 = 0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    private boolean f4926V0 = false;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    private int f4927W0 = 0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    private int f4928X0 = 0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    protected Y.b.a f4929Y0 = new Y.b.a();

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    Y.b.InterfaceC0061b f4930Z0 = null;

    @Override // X.i, X.h
    public void a(f fVar) {
        q1();
    }

    public void q1() {
        for (int i5 = 0; i5 < this.f4916M0; i5++) {
            e eVar = this.f4915L0[i5];
            if (eVar != null) {
                eVar.R0(true);
            }
        }
    }

    public boolean r1(HashSet<e> hashSet) {
        for (int i5 = 0; i5 < this.f4916M0; i5++) {
            if (hashSet.contains(this.f4915L0[i5])) {
                return true;
            }
        }
        return false;
    }

    public boolean s1() {
        return this.f4926V0;
    }
}

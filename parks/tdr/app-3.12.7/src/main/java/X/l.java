package X;

import java.util.ArrayList;

/* JADX INFO: compiled from: WidgetContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class l extends e {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public ArrayList<e> f13013L0 = new ArrayList<>();

    public void b(e eVar) {
        this.f13013L0.add(eVar);
        if (eVar.I() != null) {
            ((l) eVar.I()).q1(eVar);
        }
        eVar.Z0(this);
    }

    public ArrayList<e> o1() {
        return this.f13013L0;
    }

    public void p1() {
        ArrayList<e> arrayList = this.f13013L0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = this.f13013L0.get(i10);
            if (eVar instanceof l) {
                ((l) eVar).p1();
            }
        }
    }

    public void q1(e eVar) {
        this.f13013L0.remove(eVar);
        eVar.r0();
    }

    @Override // X.e
    public void r0() {
        this.f13013L0.clear();
        super.r0();
    }

    public void r1() {
        this.f13013L0.clear();
    }

    @Override // X.e
    public void t0(U.c cVar) {
        super.t0(cVar);
        int size = this.f13013L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f13013L0.get(i10).t0(cVar);
        }
    }
}

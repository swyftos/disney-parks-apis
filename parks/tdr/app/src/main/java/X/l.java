package X;

import java.util.ArrayList;

/* JADX INFO: compiled from: WidgetContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class l extends e {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public ArrayList<e> f4931L0 = new ArrayList<>();

    public void b(e eVar) {
        this.f4931L0.add(eVar);
        if (eVar.I() != null) {
            ((l) eVar.I()).q1(eVar);
        }
        eVar.Z0(this);
    }

    public ArrayList<e> o1() {
        return this.f4931L0;
    }

    public void p1() {
        ArrayList<e> arrayList = this.f4931L0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            e eVar = this.f4931L0.get(i5);
            if (eVar instanceof l) {
                ((l) eVar).p1();
            }
        }
    }

    public void q1(e eVar) {
        this.f4931L0.remove(eVar);
        eVar.r0();
    }

    @Override // X.e
    public void r0() {
        this.f4931L0.clear();
        super.r0();
    }

    public void r1() {
        this.f4931L0.clear();
    }

    @Override // X.e
    public void t0(U.c cVar) {
        super.t0(cVar);
        int size = this.f4931L0.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4931L0.get(i5).t0(cVar);
        }
    }
}

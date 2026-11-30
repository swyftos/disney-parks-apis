package a4;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class n extends e {
    public ArrayList<e> V0 = new ArrayList<>();

    public void c(e eVar) {
        this.V0.add(eVar);
        if (eVar.M() != null) {
            ((n) eVar.M()).x1(eVar);
        }
        eVar.g1(this);
    }

    @Override // a4.e
    public void v0() {
        this.V0.clear();
        super.v0();
    }

    public ArrayList<e> v1() {
        return this.V0;
    }

    public void w1() {
        ArrayList<e> arrayList = this.V0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            e eVar = this.V0.get(i6);
            if (eVar instanceof n) {
                ((n) eVar).w1();
            }
        }
    }

    public void x1(e eVar) {
        this.V0.remove(eVar);
        eVar.v0();
    }

    public void y1() {
        this.V0.clear();
    }

    @Override // a4.e
    public void z0(x3.c cVar) {
        super.z0(cVar);
        int size = this.V0.size();
        for (int i6 = 0; i6 < size; i6++) {
            this.V0.get(i6).z0(cVar);
        }
    }
}

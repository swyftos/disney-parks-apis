package a4;

import b4.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class j extends e implements i {
    public e[] V0 = new e[4];
    public int W0 = 0;

    @Override // a4.i
    public void a() {
        this.W0 = 0;
        Arrays.fill(this.V0, (Object) null);
    }

    @Override // a4.i
    public void b(f fVar) {
    }

    @Override // a4.i
    public void c(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i6 = this.W0 + 1;
        e[] eVarArr = this.V0;
        if (i6 > eVarArr.length) {
            this.V0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.V0;
        int i7 = this.W0;
        eVarArr2[i7] = eVar;
        this.W0 = i7 + 1;
    }

    @Override // a4.e
    public void n(e eVar, HashMap<e, e> map) {
        super.n(eVar, map);
        j jVar = (j) eVar;
        this.W0 = 0;
        int i6 = jVar.W0;
        for (int i7 = 0; i7 < i6; i7++) {
            c(map.get(jVar.V0[i7]));
        }
    }

    public void v1(ArrayList<o> arrayList, int i6, o oVar) {
        for (int i7 = 0; i7 < this.W0; i7++) {
            oVar.a(this.V0[i7]);
        }
        for (int i8 = 0; i8 < this.W0; i8++) {
            b4.i.a(this.V0[i8], i6, arrayList, oVar);
        }
    }

    public int w1(int i6) {
        int i7;
        int i8;
        for (int i9 = 0; i9 < this.W0; i9++) {
            e eVar = this.V0[i9];
            if (i6 == 0 && (i8 = eVar.S0) != -1) {
                return i8;
            }
            if (i6 == 1 && (i7 = eVar.T0) != -1) {
                return i7;
            }
        }
        return -1;
    }
}

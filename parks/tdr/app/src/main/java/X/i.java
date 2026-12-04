package X;

import Y.o;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: HelperWidget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i extends e implements h {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public e[] f4915L0 = new e[4];

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f4916M0 = 0;

    @Override // X.h
    public void b(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i5 = this.f4916M0 + 1;
        e[] eVarArr = this.f4915L0;
        if (i5 > eVarArr.length) {
            this.f4915L0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f4915L0;
        int i6 = this.f4916M0;
        eVarArr2[i6] = eVar;
        this.f4916M0 = i6 + 1;
    }

    @Override // X.h
    public void c() {
        this.f4916M0 = 0;
        Arrays.fill(this.f4915L0, (Object) null);
    }

    public void o1(ArrayList<o> arrayList, int i5, o oVar) {
        for (int i6 = 0; i6 < this.f4916M0; i6++) {
            oVar.a(this.f4915L0[i6]);
        }
        for (int i7 = 0; i7 < this.f4916M0; i7++) {
            Y.i.a(this.f4915L0[i7], i5, arrayList, oVar);
        }
    }

    public int p1(int i5) {
        int i6;
        int i7;
        for (int i8 = 0; i8 < this.f4916M0; i8++) {
            e eVar = this.f4915L0[i8];
            if (i5 == 0 && (i7 = eVar.f4798I0) != -1) {
                return i7;
            }
            if (i5 == 1 && (i6 = eVar.f4800J0) != -1) {
                return i6;
            }
        }
        return -1;
    }

    @Override // X.h
    public void a(f fVar) {
    }
}

package X;

import Y.o;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: HelperWidget.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i extends e implements h {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public e[] f12997L0 = new e[4];

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public int f12998M0 = 0;

    @Override // X.h
    public void b(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i10 = this.f12998M0 + 1;
        e[] eVarArr = this.f12997L0;
        if (i10 > eVarArr.length) {
            this.f12997L0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f12997L0;
        int i11 = this.f12998M0;
        eVarArr2[i11] = eVar;
        this.f12998M0 = i11 + 1;
    }

    @Override // X.h
    public void c() {
        this.f12998M0 = 0;
        Arrays.fill(this.f12997L0, (Object) null);
    }

    public void o1(ArrayList<o> arrayList, int i10, o oVar) {
        for (int i11 = 0; i11 < this.f12998M0; i11++) {
            oVar.a(this.f12997L0[i11]);
        }
        for (int i12 = 0; i12 < this.f12998M0; i12++) {
            Y.i.a(this.f12997L0[i12], i10, arrayList, oVar);
        }
    }

    public int p1(int i10) {
        int i11;
        int i12;
        for (int i13 = 0; i13 < this.f12998M0; i13++) {
            e eVar = this.f12997L0[i13];
            if (i10 == 0 && (i12 = eVar.f12880I0) != -1) {
                return i12;
            }
            if (i10 == 1 && (i11 = eVar.f12882J0) != -1) {
                return i11;
            }
        }
        return -1;
    }

    @Override // X.h
    public void a(f fVar) {
    }
}

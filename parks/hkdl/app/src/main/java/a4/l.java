package a4;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class l extends m {
    @Override // a4.m
    public void G1(int i6, int i7, int i8, int i9) {
        int iD1 = D1() + E1();
        int iF1 = F1() + C1();
        if (this.W0 > 0) {
            iD1 += this.V0[0].Y();
            iF1 += this.V0[0].z();
        }
        int iMax = Math.max(K(), iD1);
        int iMax2 = Math.max(J(), iF1);
        if (i6 != 1073741824) {
            if (i6 == Integer.MIN_VALUE) {
                i7 = Math.min(iMax, i7);
            } else {
                i7 = i6 == 0 ? iMax : 0;
            }
        }
        if (i8 != 1073741824) {
            if (i8 == Integer.MIN_VALUE) {
                i9 = Math.min(iMax2, i9);
            } else {
                i9 = i8 == 0 ? iMax2 : 0;
            }
        }
        L1(i7, i9);
        o1(i7);
        P0(i9);
        K1(this.W0 > 0);
    }

    @Override // a4.e
    public void g(x3.d dVar, boolean z6) {
        super.g(dVar, z6);
        if (this.W0 > 0) {
            e eVar = this.V0[0];
            eVar.w0();
            d.b bVar = d.b.LEFT;
            eVar.j(bVar, this, bVar);
            d.b bVar2 = d.b.RIGHT;
            eVar.j(bVar2, this, bVar2);
            d.b bVar3 = d.b.TOP;
            eVar.j(bVar3, this, bVar3);
            d.b bVar4 = d.b.BOTTOM;
            eVar.j(bVar4, this, bVar4);
        }
    }
}

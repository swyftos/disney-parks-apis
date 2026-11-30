package u7;

import java.nio.ByteBuffer;
import x5.u;
import z5.d0;
import z5.e0;
import z5.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class c extends n7.d {
    private final e0 a = new e0();
    private final d0 b = new d0();
    private o0 c;

    @Override // n7.d
    protected u b(n7.b bVar, ByteBuffer byteBuffer) {
        u.a eVar;
        o0 o0Var = this.c;
        if (o0Var == null || bVar.j != o0Var.f()) {
            o0 o0Var2 = new o0(((e6.f) bVar).f);
            this.c = o0Var2;
            o0Var2.a(((e6.f) bVar).f - bVar.j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.a.d0(bArrArray, iLimit);
        this.b.o(bArrArray, iLimit);
        this.b.r(39);
        long jH = (((long) this.b.h(1)) << 32) | ((long) this.b.h(32));
        this.b.r(20);
        int iH = this.b.h(12);
        int iH2 = this.b.h(8);
        this.a.g0(14);
        if (iH2 == 0) {
            eVar = new e();
        } else if (iH2 == 255) {
            eVar = a.d(this.a, iH, jH);
        } else if (iH2 == 4) {
            eVar = f.d(this.a);
        } else if (iH2 != 5) {
            eVar = iH2 != 6 ? null : g.d(this.a, jH, this.c);
        } else {
            eVar = d.d(this.a, jH, this.c);
        }
        return eVar == null ? new u(new u.a[0]) : new u(new u.a[]{eVar});
    }
}

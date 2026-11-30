package z7;

import e6.u;
import h6.b0;
import h6.c0;
import h6.l0;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class c extends s7.d {
    private final c0 a = new c0();
    private final b0 b = new b0();
    private l0 c;

    @Override // s7.d
    protected u b(s7.b bVar, ByteBuffer byteBuffer) {
        u.a eVar;
        l0 l0Var = this.c;
        if (l0Var == null || bVar.j != l0Var.f()) {
            l0 l0Var2 = new l0(bVar.f);
            this.c = l0Var2;
            l0Var2.a(bVar.f - bVar.j);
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
            eVar = a.b(this.a, iH, jH);
        } else if (iH2 == 4) {
            eVar = f.b(this.a);
        } else if (iH2 != 5) {
            eVar = iH2 != 6 ? null : g.b(this.a, jH, this.c);
        } else {
            eVar = d.b(this.a, jH, this.c);
        }
        return eVar == null ? new u(new u.a[0]) : new u(eVar);
    }
}

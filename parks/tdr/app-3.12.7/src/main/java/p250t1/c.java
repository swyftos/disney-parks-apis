package p250t1;

import J0.x;
import M0.B;
import M0.u;
import M0.v;
import java.nio.ByteBuffer;
import p160m1.b;

/* JADX INFO: compiled from: SpliceInfoDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class c extends p160m1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f51763a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f51764b = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private B f51765c;

    @Override // p160m1.c
    protected x b(b bVar, ByteBuffer byteBuffer) {
        x.b eVar;
        B b10 = this.f51765c;
        if (b10 == null || bVar.f47780j != b10.f()) {
            B b11 = new B(bVar.f19320f);
            this.f51765c = b11;
            b11.a(bVar.f19320f - bVar.f47780j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f51763a.S(bArrArray, iLimit);
        this.f51764b.o(bArrArray, iLimit);
        this.f51764b.r(39);
        long jH = (((long) this.f51764b.h(1)) << 32) | ((long) this.f51764b.h(32));
        this.f51764b.r(20);
        int iH = this.f51764b.h(12);
        int iH2 = this.f51764b.h(8);
        this.f51763a.V(14);
        if (iH2 == 0) {
            eVar = new e();
        } else if (iH2 == 255) {
            eVar = a.a(this.f51763a, iH, jH);
        } else if (iH2 == 4) {
            eVar = f.a(this.f51763a);
        } else if (iH2 != 5) {
            eVar = iH2 != 6 ? null : g.a(this.f51763a, jH, this.f51765c);
        } else {
            eVar = d.a(this.f51763a, jH, this.f51765c);
        }
        return eVar == null ? new x(new x.b[0]) : new x(eVar);
    }
}

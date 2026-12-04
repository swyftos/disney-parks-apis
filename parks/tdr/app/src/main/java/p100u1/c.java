package p100u1;

import K0.x;
import N0.B;
import N0.u;
import N0.v;
import java.nio.ByteBuffer;
import p067n1.b;

/* JADX INFO: compiled from: SpliceInfoDecoder.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class c extends p067n1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f20211a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f20212b = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private B f20213c;

    @Override // p067n1.c
    protected x b(b bVar, ByteBuffer byteBuffer) {
        x.b eVar;
        B b5 = this.f20213c;
        if (b5 == null || bVar.f19035j != b5.f()) {
            B b6 = new B(bVar.f9968f);
            this.f20213c = b6;
            b6.a(bVar.f9968f - bVar.f19035j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.f20211a.S(bArrArray, iLimit);
        this.f20212b.o(bArrArray, iLimit);
        this.f20212b.r(39);
        long jH = (((long) this.f20212b.h(1)) << 32) | ((long) this.f20212b.h(32));
        this.f20212b.r(20);
        int iH = this.f20212b.h(12);
        int iH2 = this.f20212b.h(8);
        this.f20211a.V(14);
        if (iH2 == 0) {
            eVar = new e();
        } else if (iH2 == 255) {
            eVar = a.a(this.f20211a, iH, jH);
        } else if (iH2 == 4) {
            eVar = f.a(this.f20211a);
        } else if (iH2 != 5) {
            eVar = iH2 != 6 ? null : g.a(this.f20211a, jH, this.f20213c);
        } else {
            eVar = d.a(this.f20211a, jH, this.f20213c);
        }
        return eVar == null ? new x(new x.b[0]) : new x(eVar);
    }
}

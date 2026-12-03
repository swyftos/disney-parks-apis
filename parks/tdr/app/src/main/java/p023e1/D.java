package p023e1;

import K0.x;
import N0.v;
import java.io.EOFException;
import p091s1.h;

/* JADX INFO: compiled from: Id3Peeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f16975a = new v(10);

    public x a(InterfaceC1162q interfaceC1162q, h.a aVar) throws Throwable {
        x xVarE = null;
        int i5 = 0;
        while (true) {
            try {
                interfaceC1162q.o(this.f16975a.e(), 0, 10);
                this.f16975a.U(0);
                if (this.f16975a.K() != 4801587) {
                    break;
                }
                this.f16975a.V(3);
                int iG = this.f16975a.G();
                int i6 = iG + 10;
                if (xVarE == null) {
                    byte[] bArr = new byte[i6];
                    System.arraycopy(this.f16975a.e(), 0, bArr, 0, 10);
                    interfaceC1162q.o(bArr, 10, iG);
                    xVarE = new h(aVar).e(bArr, i6);
                } else {
                    interfaceC1162q.k(iG);
                }
                i5 += i6;
            } catch (EOFException unused) {
            }
        }
        interfaceC1162q.g();
        interfaceC1162q.k(i5);
        return xVarE;
    }
}

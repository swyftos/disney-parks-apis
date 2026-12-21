package p042d1;

import J0.x;
import M0.v;
import java.io.EOFException;
import p224r1.h;

/* JADX INFO: compiled from: Id3Peeker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f32482a = new v(10);

    public x a(InterfaceC3282q interfaceC3282q, h.a aVar) throws Throwable {
        x xVarE = null;
        int i10 = 0;
        while (true) {
            try {
                interfaceC3282q.o(this.f32482a.e(), 0, 10);
                this.f32482a.U(0);
                if (this.f32482a.K() != 4801587) {
                    break;
                }
                this.f32482a.V(3);
                int iG = this.f32482a.G();
                int i11 = iG + 10;
                if (xVarE == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(this.f32482a.e(), 0, bArr, 0, 10);
                    interfaceC3282q.o(bArr, 10, iG);
                    xVarE = new h(aVar).e(bArr, i11);
                } else {
                    interfaceC3282q.k(iG);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        interfaceC3282q.f();
        interfaceC3282q.k(i10);
        return xVarE;
    }
}

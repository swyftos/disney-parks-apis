package j7;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h0 {
    private final h6.c0 a = new h6.c0(10);

    private boolean b(r rVar, int i) throws IOException {
        int i2 = 0;
        do {
            int i3 = i2 % 10;
            int i4 = i3 + 10;
            if (i3 == 0 && i2 != 0) {
                System.arraycopy(this.a.f(), 10, this.a.f(), 0, 9);
            }
            int i5 = i2 != 0 ? 1 : 10;
            try {
                rVar.peekFully(this.a.f(), i4 - i5, i5);
                this.a.f0(i3);
                this.a.e0(i4);
                if (this.a.r() == 4801587) {
                    return true;
                }
                if (j0.j(this.a.p()) != -1) {
                    return false;
                }
                if (i2 == 0) {
                    this.a.d(20);
                }
                i2++;
            } catch (EOFException unused) {
            }
        } while (i2 <= i);
        return false;
    }

    public e6.u a(r rVar, x7.h.a aVar, int i) throws Throwable {
        e6.u uVarE = null;
        int i2 = 0;
        while (b(rVar, i)) {
            int iG = this.a.g();
            this.a.g0(6);
            int iP = this.a.P();
            int i3 = iP + 10;
            if (uVarE == null) {
                byte[] bArr = new byte[i3];
                System.arraycopy(this.a.f(), iG, bArr, 0, 10);
                rVar.peekFully(bArr, 10, iP);
                uVarE = new x7.h(aVar).e(bArr, i3);
            } else {
                rVar.advancePeekPosition(iP);
            }
            i2 += i3;
        }
        rVar.resetPeekPosition();
        rVar.advancePeekPosition(i2);
        return uVarE;
    }
}

package e7;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o implements u0 {
    private final byte[] a = new byte[4096];

    @Override // e7.u0
    public void b(long j, int i, int i2, int i3, u0.a aVar) {
    }

    @Override // e7.u0
    public void c(z5.e0 e0Var, int i, int i2) {
        e0Var.g0(i);
    }

    @Override // e7.u0
    public int f(x5.h hVar, int i, boolean z, int i2) throws IOException {
        int i3 = hVar.read(this.a, 0, Math.min(this.a.length, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // e7.u0
    public void g(androidx.media3.common.a aVar) {
    }
}

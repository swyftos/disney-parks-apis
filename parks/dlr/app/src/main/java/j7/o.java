package j7;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class o implements u0 {
    private final byte[] a = new byte[RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT];

    @Override // j7.u0
    public void a(h6.c0 c0Var, int i, int i2) {
        c0Var.g0(i);
    }

    @Override // j7.u0
    public void c(long j, int i, int i2, int i3, u0.a aVar) {
    }

    @Override // j7.u0
    public void d(androidx.media3.common.a aVar) {
    }

    @Override // j7.u0
    public int f(e6.h hVar, int i, boolean z, int i2) throws IOException {
        int i3 = hVar.read(this.a, 0, Math.min(this.a.length, i));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }
}

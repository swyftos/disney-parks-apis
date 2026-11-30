package g8;

import h6.c0;
import h6.q0;
import j7.u0;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class v implements u0 {
    private final u0 a;
    private final s.a b;
    private s h;
    private androidx.media3.common.a i;
    private boolean j;
    private final d c = new d();
    private int e = 0;
    private int f = 0;
    private byte[] g = q0.f;
    private final c0 d = new c0();

    public v(u0 u0Var, s.a aVar) {
        this.a = u0Var;
        this.b = aVar;
    }

    private void i(int i) {
        int length = this.g.length;
        int i2 = this.f;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.e;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.e, bArr2, 0, i3);
        this.e = 0;
        this.f = i3;
        this.g = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(e eVar, long j, int i) {
        com.google.common.base.s.s(this.i);
        byte[] bArrA = this.c.a(eVar.a, eVar.c);
        this.d.c0(bArrA);
        this.a.e(this.d, bArrA.length);
        long j2 = eVar.b;
        if (j2 == -9223372036854775807L) {
            com.google.common.base.s.y(this.i.t == Long.MAX_VALUE);
        } else {
            long j3 = this.i.t;
            j = j3 == Long.MAX_VALUE ? j + j2 : j2 + j3;
        }
        this.a.c(j, i | 1, bArrA.length, 0, null);
    }

    @Override // j7.u0
    public void a(c0 c0Var, int i, int i2) {
        if (this.h == null) {
            this.a.a(c0Var, i, i2);
            return;
        }
        i(i);
        c0Var.u(this.g, this.f, i);
        this.f += i;
    }

    @Override // j7.u0
    public void c(final long j, final int i, int i2, int i3, u0.a aVar) {
        int i4;
        if (this.h == null) {
            this.a.c(j, i, i2, i3, aVar);
            return;
        }
        com.google.common.base.s.e(aVar == null, "DRM on subtitles is not supported");
        int i5 = (this.f - i3) - i2;
        try {
            i4 = i5;
            try {
                this.h.b(this.g, i4, i2, s.b.b(), new h6.k() { // from class: g8.u
                    @Override // h6.k
                    public final void accept(Object obj) {
                        this.a.j((e) obj, j, i);
                    }
                });
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                if (!this.j) {
                    throw runtimeException;
                }
                h6.t.i("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e2) {
            e = e2;
            i4 = i5;
        }
        int i10 = i4 + i2;
        this.e = i10;
        if (i10 == this.f) {
            this.e = 0;
            this.f = 0;
        }
    }

    @Override // j7.u0
    public void d(androidx.media3.common.a aVar) {
        com.google.common.base.s.s(aVar.o);
        com.google.common.base.s.d(e6.v.k(aVar.o) == 3);
        if (!aVar.equals(this.i)) {
            this.i = aVar;
            this.h = this.b.a(aVar) ? this.b.c(aVar) : null;
        }
        if (this.h == null) {
            this.a.d(aVar);
        } else {
            this.a.d(aVar.b().y0("application/x-media3-cues").U(aVar.o).C0(Long.MAX_VALUE).Y(this.b.b(aVar)).P());
        }
    }

    @Override // j7.u0
    public int f(e6.h hVar, int i, boolean z, int i2) throws IOException {
        if (this.h == null) {
            return this.a.f(hVar, i, z, i2);
        }
        i(i);
        int i3 = hVar.read(this.g, this.f, i);
        if (i3 != -1) {
            this.f += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public void k(boolean z) {
        this.j = z;
    }
}

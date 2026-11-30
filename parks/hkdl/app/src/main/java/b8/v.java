package b8;

import e7.u0;
import java.io.EOFException;
import java.io.IOException;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class v implements u0 {
    private final u0 a;
    private final s.a b;
    private s h;
    private androidx.media3.common.a i;
    private boolean j;
    private final d c = new d();
    private int e = 0;
    private int f = 0;
    private byte[] g = t0.f;
    private final e0 d = new e0();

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
        com.google.common.base.p.s(this.i);
        byte[] bArrA = this.c.a(eVar.a, eVar.c);
        this.d.c0(bArrA);
        this.a.a(this.d, bArrA.length);
        long j2 = eVar.b;
        if (j2 == -9223372036854775807L) {
            com.google.common.base.p.y(this.i.t == Long.MAX_VALUE);
        } else {
            long j3 = this.i.t;
            j = j3 == Long.MAX_VALUE ? j + j2 : j2 + j3;
        }
        this.a.b(j, i | 1, bArrA.length, 0, null);
    }

    @Override // e7.u0
    public void b(final long j, final int i, int i2, int i3, u0.a aVar) {
        int i4;
        if (this.h == null) {
            this.a.b(j, i, i2, i3, aVar);
            return;
        }
        com.google.common.base.p.e(aVar == null, "DRM on subtitles is not supported");
        int i5 = (this.f - i3) - i2;
        try {
            i4 = i5;
            try {
                this.h.a(this.g, i4, i2, s.b.b(), new z5.m() { // from class: b8.u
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
                z5.v.i("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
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

    @Override // e7.u0
    public void c(e0 e0Var, int i, int i2) {
        if (this.h == null) {
            this.a.c(e0Var, i, i2);
            return;
        }
        i(i);
        e0Var.u(this.g, this.f, i);
        this.f += i;
    }

    @Override // e7.u0
    public int f(x5.h hVar, int i, boolean z, int i2) throws IOException {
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

    @Override // e7.u0
    public void g(androidx.media3.common.a aVar) {
        com.google.common.base.p.s(aVar.o);
        com.google.common.base.p.d(x5.v.k(aVar.o) == 3);
        if (!aVar.equals(this.i)) {
            this.i = aVar;
            this.h = this.b.a(aVar) ? this.b.c(aVar) : null;
        }
        if (this.h == null) {
            this.a.g(aVar);
        } else {
            this.a.g(aVar.b().y0("application/x-media3-cues").U(aVar.o).C0(Long.MAX_VALUE).Y(this.b.b(aVar)).P());
        }
    }

    public void k(boolean z) {
        this.j = z;
    }
}

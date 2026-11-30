package b8;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import e7.i0;
import e7.m0;
import e7.u0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import x5.w;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class o implements e7.q {
    private final s a;
    private final androidx.media3.common.a c;
    private final List<b> d;
    private u0 g;
    private int h;
    private int i;
    private long[] j;
    private long k;
    private final d b = new d();
    private byte[] f = t0.f;
    private final e0 e = new e0();

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements Comparable<b> {
        private final long a;
        private final byte[] b;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.a, bVar.a);
        }

        private b(long j, byte[] bArr) {
            this.a = j;
            this.b = bArr;
        }
    }

    public o(s sVar, androidx.media3.common.a aVar) {
        this.a = sVar;
        this.c = aVar != null ? aVar.b().y0("application/x-media3-cues").U(aVar.o).Y(sVar.b()).P() : null;
        this.d = new ArrayList();
        this.i = 0;
        this.j = t0.g;
        this.k = -9223372036854775807L;
    }

    public static /* synthetic */ void g(o oVar, e eVar) {
        oVar.getClass();
        b bVar = new b(eVar.b, oVar.b.a(eVar.a, eVar.c));
        oVar.d.add(bVar);
        long j = oVar.k;
        if (j == -9223372036854775807L || eVar.d >= j) {
            oVar.l(bVar);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void h() throws w, IOException {
        try {
            long j = this.k;
            this.a.a(this.f, 0, this.h, j != -9223372036854775807L ? s.b.c(j) : s.b.b(), new z5.m() { // from class: b8.n
                public final void accept(Object obj) {
                    o.g(this.a, (e) obj);
                }
            });
            Collections.sort(this.d);
            this.j = new long[this.d.size()];
            for (int i = 0; i < this.d.size(); i++) {
                this.j[i] = this.d.get(i).a;
            }
            this.f = t0.f;
        } catch (RuntimeException e) {
            throw w.a("SubtitleParser failed.", e);
        }
    }

    private boolean i(e7.r rVar) throws IOException {
        byte[] bArr = this.f;
        if (bArr.length == this.h) {
            this.f = Arrays.copyOf(bArr, bArr.length + BmLocated.HALF_TOP);
        }
        byte[] bArr2 = this.f;
        int i = this.h;
        int i2 = rVar.read(bArr2, i, bArr2.length - i);
        if (i2 != -1) {
            this.h += i2;
        }
        long length = rVar.getLength();
        return (length != -1 && ((long) this.h) == length) || i2 == -1;
    }

    private boolean j(e7.r rVar) throws IOException {
        return rVar.a((rVar.getLength() > (-1L) ? 1 : (rVar.getLength() == (-1L) ? 0 : -1)) != 0 ? com.google.common.primitives.g.e(rVar.getLength()) : BmLocated.HALF_TOP) == -1;
    }

    private void k() {
        long j = this.k;
        for (int iH = j == -9223372036854775807L ? 0 : t0.h(this.j, j, true, true); iH < this.d.size(); iH++) {
            l(this.d.get(iH));
        }
    }

    private void l(b bVar) {
        com.google.common.base.p.s(this.g);
        int length = bVar.b.length;
        this.e.c0(bVar.b);
        this.g.a(this.e, length);
        this.g.b(bVar.a, 1, length, 0, null);
    }

    @Override // e7.q
    public void a(long j, long j2) {
        int i = this.i;
        com.google.common.base.p.y((i == 0 || i == 5) ? false : true);
        this.k = j2;
        if (this.i == 2) {
            this.i = 1;
        }
        if (this.i == 4) {
            this.i = 3;
        }
    }

    @Override // e7.q
    public void b(e7.s sVar) {
        com.google.common.base.p.y(this.i == 0);
        u0 u0VarD = sVar.d(0, 3);
        this.g = u0VarD;
        androidx.media3.common.a aVar = this.c;
        if (aVar != null) {
            u0VarD.g(aVar);
            sVar.p();
            sVar.k(new i0(new long[]{0}, new long[]{0}, -9223372036854775807L));
        }
        this.i = 1;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // e7.q
    public int c(e7.r rVar, m0 m0Var) throws w, IOException {
        int i = this.i;
        com.google.common.base.p.y((i == 0 || i == 5) ? false : true);
        if (this.i == 1) {
            int iE = rVar.getLength() != -1 ? com.google.common.primitives.g.e(rVar.getLength()) : BmLocated.HALF_TOP;
            if (iE > this.f.length) {
                this.f = new byte[iE];
            }
            this.h = 0;
            this.i = 2;
        }
        if (this.i == 2 && i(rVar)) {
            h();
            this.i = 4;
        }
        if (this.i == 3 && j(rVar)) {
            k();
            this.i = 4;
        }
        return this.i == 4 ? -1 : 0;
    }

    @Override // e7.q
    public boolean f(e7.r rVar) throws IOException {
        return true;
    }

    @Override // e7.q
    public void release() {
        if (this.i == 5) {
            return;
        }
        this.a.reset();
        this.i = 5;
    }
}

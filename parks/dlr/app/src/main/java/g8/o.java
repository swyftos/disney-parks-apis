package g8;

import e6.w;
import h6.c0;
import h6.q0;
import j7.i0;
import j7.m0;
import j7.u0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class o implements j7.q {
    private final s a;
    private final androidx.media3.common.a c;
    private final List<b> d;
    private u0 g;
    private int h;
    private int i;
    private long[] j;
    private long k;
    private final d b = new d();
    private byte[] f = q0.f;
    private final c0 e = new c0();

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
        this.c = aVar != null ? aVar.b().y0("application/x-media3-cues").U(aVar.o).Y(sVar.a()).P() : null;
        this.d = new ArrayList();
        this.i = 0;
        this.j = q0.g;
        this.k = -9223372036854775807L;
    }

    public static /* synthetic */ void a(o oVar, e eVar) {
        oVar.getClass();
        b bVar = new b(eVar.b, oVar.b.a(eVar.a, eVar.c));
        oVar.d.add(bVar);
        long j = oVar.k;
        if (j == -9223372036854775807L || eVar.d >= j) {
            oVar.k(bVar);
        }
    }

    private void g() throws IOException {
        try {
            long j = this.k;
            this.a.b(this.f, 0, this.h, j != -9223372036854775807L ? s.b.c(j) : s.b.b(), new h6.k() { // from class: g8.n
                @Override // h6.k
                public final void accept(Object obj) {
                    o.a(this.a, (e) obj);
                }
            });
            Collections.sort(this.d);
            this.j = new long[this.d.size()];
            for (int i = 0; i < this.d.size(); i++) {
                this.j[i] = this.d.get(i).a;
            }
            this.f = q0.f;
        } catch (RuntimeException e) {
            throw w.a("SubtitleParser failed.", e);
        }
    }

    private boolean h(j7.r rVar) throws IOException {
        byte[] bArr = this.f;
        if (bArr.length == this.h) {
            this.f = Arrays.copyOf(bArr, bArr.length + 1024);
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

    private boolean i(j7.r rVar) throws IOException {
        return rVar.skip((rVar.getLength() > (-1L) ? 1 : (rVar.getLength() == (-1L) ? 0 : -1)) != 0 ? com.google.common.primitives.g.e(rVar.getLength()) : 1024) == -1;
    }

    private void j() {
        long j = this.k;
        for (int iH = j == -9223372036854775807L ? 0 : q0.h(this.j, j, true, true); iH < this.d.size(); iH++) {
            k(this.d.get(iH));
        }
    }

    private void k(b bVar) {
        com.google.common.base.s.s(this.g);
        int length = bVar.b.length;
        this.e.c0(bVar.b);
        this.g.e(this.e, length);
        this.g.c(bVar.a, 1, length, 0, null);
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        com.google.common.base.s.y(this.i == 0);
        u0 u0VarTrack = sVar.track(0, 3);
        this.g = u0VarTrack;
        androidx.media3.common.a aVar = this.c;
        if (aVar != null) {
            u0VarTrack.d(aVar);
            sVar.endTracks();
            sVar.e(new i0(new long[]{0}, new long[]{0}, -9223372036854775807L));
        }
        this.i = 1;
    }

    @Override // j7.q
    public int e(j7.r rVar, m0 m0Var) throws IOException {
        int i = this.i;
        com.google.common.base.s.y((i == 0 || i == 5) ? false : true);
        if (this.i == 1) {
            int iE = rVar.getLength() != -1 ? com.google.common.primitives.g.e(rVar.getLength()) : 1024;
            if (iE > this.f.length) {
                this.f = new byte[iE];
            }
            this.h = 0;
            this.i = 2;
        }
        if (this.i == 2 && h(rVar)) {
            g();
            this.i = 4;
        }
        if (this.i == 3 && i(rVar)) {
            j();
            this.i = 4;
        }
        return this.i == 4 ? -1 : 0;
    }

    @Override // j7.q
    public boolean f(j7.r rVar) throws IOException {
        return true;
    }

    @Override // j7.q
    public void release() {
        if (this.i == 5) {
            return;
        }
        this.a.reset();
        this.i = 5;
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        int i = this.i;
        com.google.common.base.s.y((i == 0 || i == 5) ? false : true);
        this.k = j2;
        if (this.i == 2) {
            this.i = 1;
        }
        if (this.i == 4) {
            this.i = 3;
        }
    }
}

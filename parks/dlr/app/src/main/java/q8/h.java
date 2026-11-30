package q8;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class h implements j7.q {
    public static final j7.v m = new j7.v() { // from class: q8.g
        @Override // j7.v
        public final j7.q[] createExtractors() {
            return h.a();
        }
    };
    private final int a;
    private final i b;
    private final h6.c0 c;
    private final h6.c0 d;
    private final h6.b0 e;
    private j7.s f;
    private long g;
    private long h;
    private int i;
    private boolean j;
    private boolean k;
    private boolean l;

    public h() {
        this(0);
    }

    public static /* synthetic */ j7.q[] a() {
        return new j7.q[]{new h()};
    }

    private void g(j7.r rVar) throws IOException {
        if (this.j) {
            return;
        }
        this.i = -1;
        rVar.resetPeekPosition();
        long j = 0;
        if (rVar.getPosition() == 0) {
            k(rVar);
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                if (rVar.peekFully(this.d.f(), 0, 2, true)) {
                    this.d.f0(0);
                    if (!i.k(this.d.Y())) {
                        break;
                    }
                    if (rVar.peekFully(this.d.f(), 0, 4, true)) {
                        this.e.p(14);
                        int iH = this.e.h(13);
                        if (iH <= 6) {
                            this.j = true;
                            throw e6.w.a("Malformed ADTS stream", null);
                        }
                        j += (long) iH;
                        i2++;
                        if (i2 != 1000 && rVar.advancePeekPosition(iH - 6, true)) {
                        }
                    }
                }
            } catch (EOFException unused) {
            }
            i = i2;
            break;
        }
        rVar.resetPeekPosition();
        if (i > 0) {
            this.i = (int) (j / ((long) i));
        } else {
            this.i = -1;
        }
        this.j = true;
    }

    private static int h(int i, long j) {
        return (int) ((((long) i) * 8000000) / j);
    }

    private j7.n0 i(long j, boolean z) {
        return new j7.j(j, this.h, h(this.i, this.b.i()), this.i, z);
    }

    private void j(long j, boolean z) {
        if (this.l) {
            return;
        }
        boolean z2 = (this.a & 1) != 0 && this.i > 0;
        if (z2 && this.b.i() == -9223372036854775807L && !z) {
            return;
        }
        if (!z2 || this.b.i() == -9223372036854775807L) {
            this.f.e(new j7.n0.b(-9223372036854775807L));
        } else {
            this.f.e(i(j, (this.a & 2) != 0));
        }
        this.l = true;
    }

    private int k(j7.r rVar) throws IOException {
        int i = 0;
        while (true) {
            rVar.peekFully(this.d.f(), 0, 10);
            this.d.f0(0);
            if (this.d.T() != 4801587) {
                break;
            }
            this.d.g0(3);
            int iP = this.d.P();
            i += iP + 10;
            rVar.advancePeekPosition(iP);
        }
        rVar.resetPeekPosition();
        rVar.advancePeekPosition(i);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        this.f = sVar;
        this.b.b(sVar, new l0.d(0, 1));
        sVar.endTracks();
    }

    @Override // j7.q
    public int e(j7.r rVar, j7.m0 m0Var) throws IOException {
        com.google.common.base.s.s(this.f);
        long length = rVar.getLength();
        int i = this.a;
        if ((i & 2) != 0 || ((i & 1) != 0 && length != -1)) {
            g(rVar);
        }
        int i2 = rVar.read(this.c.f(), 0, RecyclerView.n.FLAG_MOVED);
        boolean z = i2 == -1;
        j(length, z);
        if (z) {
            return -1;
        }
        this.c.f0(0);
        this.c.e0(i2);
        if (!this.k) {
            this.b.packetStarted(this.g, 4);
            this.k = true;
        }
        this.b.a(this.c);
        return 0;
    }

    @Override // j7.q
    public boolean f(j7.r rVar) throws IOException {
        int iK = k(rVar);
        int i = iK;
        int i2 = 0;
        int i3 = 0;
        do {
            rVar.peekFully(this.d.f(), 0, 2);
            this.d.f0(0);
            if (i.k(this.d.Y())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                rVar.peekFully(this.d.f(), 0, 4);
                this.e.p(14);
                int iH = this.e.h(13);
                if (iH <= 6) {
                    i++;
                    rVar.resetPeekPosition();
                    rVar.advancePeekPosition(i);
                } else {
                    rVar.advancePeekPosition(iH - 6);
                    i3 += iH;
                }
            } else {
                i++;
                rVar.resetPeekPosition();
                rVar.advancePeekPosition(i);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iK < 8192);
        return false;
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        this.k = false;
        this.b.seek();
        this.g = j2;
    }

    public h(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new i(true, "audio/mp4a-latm");
        this.c = new h6.c0(RecyclerView.n.FLAG_MOVED);
        this.i = -1;
        this.h = -1L;
        h6.c0 c0Var = new h6.c0(10);
        this.d = c0Var;
        this.e = new h6.b0(c0Var.f());
    }
}

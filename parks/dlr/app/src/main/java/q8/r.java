package q8;

import j7.u0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class r implements m {
    private final String a;
    private u0 c;
    private boolean d;
    private int f;
    private int g;
    private final h6.c0 b = new h6.c0(10);
    private long e = -9223372036854775807L;

    public r(String str) {
        this.a = str;
    }

    @Override // q8.m
    public void a(h6.c0 c0Var) {
        com.google.common.base.s.s(this.c);
        if (this.d) {
            int iA = c0Var.a();
            int i = this.g;
            if (i < 10) {
                int iMin = Math.min(iA, 10 - i);
                System.arraycopy(c0Var.f(), c0Var.g(), this.b.f(), this.g, iMin);
                if (this.g + iMin == 10) {
                    this.b.f0(0);
                    if (73 != this.b.Q() || 68 != this.b.Q() || 51 != this.b.Q()) {
                        h6.t.h("Id3Reader", "Discarding invalid ID3 tag");
                        this.d = false;
                        return;
                    } else {
                        this.b.g0(3);
                        this.f = this.b.P() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iA, this.f - this.g);
            this.c.e(c0Var, iMin2);
            this.g += iMin2;
        }
    }

    @Override // q8.m
    public void b(j7.s sVar, l0.d dVar) {
        dVar.a();
        u0 u0VarTrack = sVar.track(dVar.c(), 5);
        this.c = u0VarTrack;
        u0VarTrack.d(new androidx.media3.common.a.b().j0(dVar.b()).W(this.a).y0("application/id3").P());
    }

    @Override // q8.m
    public void c(boolean z) {
        int i;
        com.google.common.base.s.s(this.c);
        if (this.d && (i = this.f) != 0 && this.g == i) {
            com.google.common.base.s.y(this.e != -9223372036854775807L);
            this.c.c(this.e, 1, this.f, 0, null);
            this.d = false;
        }
    }

    @Override // q8.m
    public void packetStarted(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.d = true;
        this.e = j;
        this.f = 0;
        this.g = 0;
    }

    @Override // q8.m
    public void seek() {
        this.d = false;
        this.e = -9223372036854775807L;
    }
}

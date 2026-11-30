package q8;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b implements j7.q {
    public static final j7.v d = new j7.v() { // from class: q8.a
        @Override // j7.v
        public final j7.q[] createExtractors() {
            return b.a();
        }
    };
    private final c a = new c("audio/ac3");
    private final h6.c0 b = new h6.c0(2786);
    private boolean c;

    public static /* synthetic */ j7.q[] a() {
        return new j7.q[]{new b()};
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        this.a.b(sVar, new l0.d(0, 1));
        sVar.endTracks();
        sVar.e(new j7.n0.b(-9223372036854775807L));
    }

    @Override // j7.q
    public int e(j7.r rVar, j7.m0 m0Var) throws IOException {
        int i = rVar.read(this.b.f(), 0, 2786);
        if (i == -1) {
            return -1;
        }
        this.b.f0(0);
        this.b.e0(i);
        if (!this.c) {
            this.a.packetStarted(0L, 4);
            this.c = true;
        }
        this.a.a(this.b);
        return 0;
    }

    @Override // j7.q
    public boolean f(j7.r rVar) throws IOException {
        h6.c0 c0Var = new h6.c0(10);
        int i = 0;
        while (true) {
            rVar.peekFully(c0Var.f(), 0, 10);
            c0Var.f0(0);
            if (c0Var.T() != 4801587) {
                break;
            }
            c0Var.g0(3);
            int iP = c0Var.P();
            i += iP + 10;
            rVar.advancePeekPosition(iP);
        }
        rVar.resetPeekPosition();
        rVar.advancePeekPosition(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            rVar.peekFully(c0Var.f(), 0, 6);
            c0Var.f0(0);
            if (c0Var.Y() != 2935) {
                rVar.resetPeekPosition();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                rVar.advancePeekPosition(i3);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iG = j7.b.g(c0Var.f());
                if (iG == -1) {
                    return false;
                }
                rVar.advancePeekPosition(iG - 6);
            }
        }
    }

    @Override // j7.q
    public void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        this.c = false;
        this.a.seek();
    }
}

package q8;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements j7.q {
    public static final j7.v d = new j7.v() { // from class: q8.d
        @Override // j7.v
        public final j7.q[] createExtractors() {
            return e.a();
        }
    };
    private final f a = new f("audio/ac4");
    private final h6.c0 b = new h6.c0(16384);
    private boolean c;

    public static /* synthetic */ j7.q[] a() {
        return new j7.q[]{new e()};
    }

    @Override // j7.q
    public void b(j7.s sVar) {
        this.a.b(sVar, new l0.d(0, 1));
        sVar.endTracks();
        sVar.e(new j7.n0.b(-9223372036854775807L));
    }

    @Override // j7.q
    public int e(j7.r rVar, j7.m0 m0Var) throws IOException {
        int i = rVar.read(this.b.f(), 0, 16384);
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
            rVar.peekFully(c0Var.f(), 0, 7);
            c0Var.f0(0);
            int iY = c0Var.Y();
            if (iY == 44096 || iY == 44097) {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int iH = j7.c.h(c0Var.f(), iY);
                if (iH == -1) {
                    return false;
                }
                rVar.advancePeekPosition(iH - 7);
            } else {
                rVar.resetPeekPosition();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                rVar.advancePeekPosition(i3);
                i2 = 0;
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

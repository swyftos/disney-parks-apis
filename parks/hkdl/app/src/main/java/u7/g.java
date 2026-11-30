package u7;

import z5.e0;
import z5.o0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class g extends b {
    public final long a;
    public final long b;

    private g(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    static g d(e0 e0Var, long j, o0 o0Var) {
        long jE = e(e0Var, j);
        return new g(jE, o0Var.b(jE));
    }

    static long e(e0 e0Var, long j) {
        long jQ = e0Var.Q();
        if ((128 & jQ) != 0) {
            return 8589934591L & ((((jQ & 1) << 32) | e0Var.S()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // u7.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.a + ", playbackPositionUs= " + this.b + " }";
    }
}

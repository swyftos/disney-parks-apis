package z7;

import h6.c0;
import h6.l0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g extends b {
    public final long a;
    public final long b;

    private g(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    static g b(c0 c0Var, long j, l0 l0Var) {
        long jC = c(c0Var, j);
        return new g(jC, l0Var.b(jC));
    }

    static long c(c0 c0Var, long j) {
        long jQ = c0Var.Q();
        if ((128 & jQ) != 0) {
            return 8589934591L & ((((jQ & 1) << 32) | c0Var.S()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // z7.b
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.a + ", playbackPositionUs= " + this.b + " }";
    }
}

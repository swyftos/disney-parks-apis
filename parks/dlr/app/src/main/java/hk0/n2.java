package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class n2 {
    public final long b;
    public final boolean a = false;
    public final m3 c = new m3("FrameCoordinator", new me(jj.COMMON).a());
    public long d = -1;

    public n2(long j) {
        this.b = j;
    }

    public final p0 a(long j, boolean z) {
        long j2 = this.d;
        boolean z2 = j <= j2;
        if (!z2) {
            long j3 = this.b;
            if (j3 != -1 && j > j3) {
                m3 m3Var = this.c;
                o1 message = new o1(j, this);
                m3Var.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                return new p0(l.DROP_FRAME, false, true, 2);
            }
        } else if (this.a && !z) {
            Object[] args = {Long.valueOf(j2), Long.valueOf(j)};
            Intrinsics.checkNotNullParameter(args, "args");
            return new p0(l.DROP_FRAME, true, false, 4);
        }
        this.d = j;
        return new p0(l.SUCCESS, z2, false, 4);
    }
}

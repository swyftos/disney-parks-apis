package hk0;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pj extends s9 {
    public static final y1 b = new y1("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);
    public final ThreadFactory a;

    public pj(y1 y1Var) {
        this.a = y1Var;
    }

    @Override // hk0.s9
    public final s8 c() {
        return new qk(this.a);
    }
}

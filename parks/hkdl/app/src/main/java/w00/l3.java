package w00;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l3 implements dl0.e<ScheduledExecutorService> {
    private final k1 module;

    private l3(k1 k1Var) {
        this.module = k1Var;
    }

    public static l3 a(k1 k1Var) {
        return new l3(k1Var);
    }

    public static ScheduledExecutorService c(k1 k1Var) {
        return (ScheduledExecutorService) dl0.i.e(k1Var.z0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScheduledExecutorService get() {
        return c(this.module);
    }
}

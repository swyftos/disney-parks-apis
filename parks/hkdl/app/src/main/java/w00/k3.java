package w00;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k3 implements dl0.e<ExecutorService> {
    private final k1 module;

    private k3(k1 k1Var) {
        this.module = k1Var;
    }

    public static k3 a(k1 k1Var) {
        return new k3(k1Var);
    }

    public static ExecutorService c(k1 k1Var) {
        return (ExecutorService) dl0.i.e(k1Var.y0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ExecutorService get() {
        return c(this.module);
    }
}

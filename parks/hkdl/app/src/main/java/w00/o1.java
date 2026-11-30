package w00;

import java.util.UUID;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o1 implements dl0.e<UUID> {
    private final k1 module;

    private o1(k1 k1Var) {
        this.module = k1Var;
    }

    public static o1 a(k1 k1Var) {
        return new o1(k1Var);
    }

    public static UUID c(k1 k1Var) {
        return (UUID) dl0.i.e(k1Var.C());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public UUID get() {
        return c(this.module);
    }
}

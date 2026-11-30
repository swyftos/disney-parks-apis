package w00;

import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class y3 implements dl0.e<Set<Class<? extends com.disney.wdpro.commons.d>>> {
    private final k1 module;

    private y3(k1 k1Var) {
        this.module = k1Var;
    }

    public static y3 a(k1 k1Var) {
        return new y3(k1Var);
    }

    public static Set<Class<? extends com.disney.wdpro.commons.d>> c(k1 k1Var) {
        return (Set) dl0.i.e(k1Var.M0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<Class<? extends com.disney.wdpro.commons.d>> get() {
        return c(this.module);
    }
}

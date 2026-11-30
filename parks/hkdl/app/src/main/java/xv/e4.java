package xv;

import com.disney.wdpro.dash.dash_secure.DashSecureConfig;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e4 implements dl0.e<DashSecureConfig> {
    private final c2 module;

    private e4(c2 c2Var) {
        this.module = c2Var;
    }

    public static e4 a(c2 c2Var) {
        return new e4(c2Var);
    }

    public static DashSecureConfig c(c2 c2Var) {
        return (DashSecureConfig) dl0.i.e(c2Var.b0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DashSecureConfig get() {
        return c(this.module);
    }
}

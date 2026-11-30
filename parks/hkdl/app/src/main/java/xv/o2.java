package xv;

import com.disney.wdpro.httpclient.authentication.AuthConfig;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o2 implements dl0.e<AuthConfig> {
    private final c2 module;

    private o2(c2 c2Var) {
        this.module = c2Var;
    }

    public static o2 a(c2 c2Var) {
        return new o2(c2Var);
    }

    public static AuthConfig c(c2 c2Var) {
        return (AuthConfig) dl0.i.e(c2Var.l());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AuthConfig get() {
        return c(this.module);
    }
}

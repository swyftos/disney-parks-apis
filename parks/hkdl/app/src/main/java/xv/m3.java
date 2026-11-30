package xv;

import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m3 implements dl0.e<OAuthNotifier> {
    private final c2 module;

    private m3(c2 c2Var) {
        this.module = c2Var;
    }

    public static m3 a(c2 c2Var) {
        return new m3(c2Var);
    }

    public static OAuthNotifier c(c2 c2Var) {
        return (OAuthNotifier) dl0.i.e(c2Var.J());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OAuthNotifier get() {
        return c(this.module);
    }
}

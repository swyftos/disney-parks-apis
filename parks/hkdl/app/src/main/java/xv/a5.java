package xv;

import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a5 implements dl0.e<ProfilePluginProvider> {
    private final v4 module;

    private a5(v4 v4Var) {
        this.module = v4Var;
    }

    public static a5 a(v4 v4Var) {
        return new a5(v4Var);
    }

    public static ProfilePluginProvider c(v4 v4Var) {
        return (ProfilePluginProvider) dl0.i.e(v4Var.f());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfilePluginProvider get() {
        return c(this.module);
    }
}

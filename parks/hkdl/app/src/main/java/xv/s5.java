package xv;

import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s5 implements dl0.e<ProfileIdentityNewRelicLogger> {
    private final dl0.j<qm.n> crashHelperProvider;
    private final e5 module;
    private final dl0.j<ProfileEnvironment> profileEnvironmentProvider;

    private s5(e5 e5Var, dl0.j<qm.n> jVar, dl0.j<ProfileEnvironment> jVar2) {
        this.module = e5Var;
        this.crashHelperProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
    }

    public static s5 a(e5 e5Var, dl0.j<qm.n> jVar, dl0.j<ProfileEnvironment> jVar2) {
        return new s5(e5Var, jVar, jVar2);
    }

    public static ProfileIdentityNewRelicLogger c(e5 e5Var, qm.n nVar, ProfileEnvironment profileEnvironment) {
        return (ProfileIdentityNewRelicLogger) dl0.i.e(e5Var.n(nVar, profileEnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileIdentityNewRelicLogger get() {
        return c(this.module, (qm.n) this.crashHelperProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}

package xv;

import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class u5 implements dl0.e<ProfileNewRelicLogger> {
    private final dl0.j<qm.n> crashHelperProvider;
    private final e5 module;
    private final dl0.j<ProfileEnvironment> profileEnvironmentProvider;

    private u5(e5 e5Var, dl0.j<qm.n> jVar, dl0.j<ProfileEnvironment> jVar2) {
        this.module = e5Var;
        this.crashHelperProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
    }

    public static u5 a(e5 e5Var, dl0.j<qm.n> jVar, dl0.j<ProfileEnvironment> jVar2) {
        return new u5(e5Var, jVar, jVar2);
    }

    public static ProfileNewRelicLogger c(e5 e5Var, qm.n nVar, ProfileEnvironment profileEnvironment) {
        return (ProfileNewRelicLogger) dl0.i.e(e5Var.p(nVar, profileEnvironment));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfileNewRelicLogger get() {
        return c(this.module, (qm.n) this.crashHelperProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get());
    }
}

package h10;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import javax.inject.Provider;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<ProfileManager> profileManagerProvider;
    private final dl0.j<u> secretConfigProvider;

    private g(dl0.j<u> jVar, dl0.j<js.j> jVar2, dl0.j<bp.a> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<ProfileManager> jVar5) {
        this.secretConfigProvider = jVar;
        this.experienceRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
    }

    public static g a(dl0.j<u> jVar, dl0.j<js.j> jVar2, dl0.j<bp.a> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<ProfileManager> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(u uVar, js.j jVar, bp.a aVar, AuthenticationManager authenticationManager, Provider<ProfileManager> provider) {
        return new f(uVar, jVar, aVar, authenticationManager, provider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((u) this.secretConfigProvider.get(), (js.j) this.experienceRepositoryProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), this.profileManagerProvider);
    }
}

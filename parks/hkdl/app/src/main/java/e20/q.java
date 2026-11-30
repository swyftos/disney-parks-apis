package e20;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class q implements dl0.e<p> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<c10.c> brazeHelperProvider;
    private final dl0.j<ProfileManager> profileManagerProvider;

    private q(dl0.j<c10.c> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<ProfileManager> jVar3) {
        this.brazeHelperProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileManagerProvider = jVar3;
    }

    public static q a(dl0.j<c10.c> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<ProfileManager> jVar3) {
        return new q(jVar, jVar2, jVar3);
    }

    public static p c(c10.c cVar, AuthenticationManager authenticationManager, ProfileManager profileManager) {
        return new p(cVar, authenticationManager, profileManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p get() {
        return c((c10.c) this.brazeHelperProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (ProfileManager) this.profileManagerProvider.get());
    }
}

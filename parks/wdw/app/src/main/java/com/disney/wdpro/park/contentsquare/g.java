package com.disney.wdpro.park.contentsquare;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<oo.j> experienceRepositoryProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<u> secretConfigProvider;

    private g(jm0.j<u> jVar, jm0.j<oo.j> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<ProfileManager> jVar5) {
        this.secretConfigProvider = jVar;
        this.experienceRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
    }

    public static g a(jm0.j<u> jVar, jm0.j<oo.j> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3, jm0.j<AuthenticationManager> jVar4, jm0.j<ProfileManager> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(u uVar, oo.j jVar, com.disney.wdpro.commons.utils.a aVar, AuthenticationManager authenticationManager, Provider<ProfileManager> provider) {
        return new f(uVar, jVar, aVar, authenticationManager, provider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((u) this.secretConfigProvider.get(), (oo.j) this.experienceRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), this.profileManagerProvider);
    }
}

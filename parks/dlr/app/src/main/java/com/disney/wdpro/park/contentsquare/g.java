package com.disney.wdpro.park.contentsquare;

import com.disney.wdpro.park.settings.u;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<yn.i> experienceRepositoryProvider;
    private final tk0.j<ProfileManager> profileManagerProvider;
    private final tk0.j<u> secretConfigProvider;

    private g(tk0.j<u> jVar, tk0.j<yn.i> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<ProfileManager> jVar5) {
        this.secretConfigProvider = jVar;
        this.experienceRepositoryProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.profileManagerProvider = jVar5;
    }

    public static g a(tk0.j<u> jVar, tk0.j<yn.i> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar4, tk0.j<ProfileManager> jVar5) {
        return new g(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static f c(u uVar, yn.i iVar, com.disney.wdpro.commons.utils.a aVar, com.disney.wdpro.httpclient.authentication.f fVar, Provider<ProfileManager> provider) {
        return new f(uVar, iVar, aVar, fVar, provider);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((u) this.secretConfigProvider.get(), (yn.i) this.experienceRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), this.profileManagerProvider);
    }
}

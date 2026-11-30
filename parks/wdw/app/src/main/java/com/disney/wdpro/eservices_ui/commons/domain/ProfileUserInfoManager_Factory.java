package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class ProfileUserInfoManager_Factory implements jm0.e<ProfileUserInfoManager> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<ProfileManager> profileManagerProvider;

    private ProfileUserInfoManager_Factory(j<AuthenticationManager> jVar, j<ProfileManager> jVar2, j<o> jVar3) {
        this.authenticationManagerProvider = jVar;
        this.profileManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static ProfileUserInfoManager_Factory create(j<AuthenticationManager> jVar, j<ProfileManager> jVar2, j<o> jVar3) {
        return new ProfileUserInfoManager_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileUserInfoManager newInstance(AuthenticationManager authenticationManager, im0.a<ProfileManager> aVar, o oVar) {
        return new ProfileUserInfoManager(authenticationManager, aVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileUserInfoManager m291get() {
        return newInstance((AuthenticationManager) this.authenticationManagerProvider.get(), jm0.d.c(this.profileManagerProvider), (o) this.crashHelperProvider.get());
    }
}

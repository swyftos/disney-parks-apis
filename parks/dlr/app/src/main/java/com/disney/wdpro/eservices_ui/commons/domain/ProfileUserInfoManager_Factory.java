package com.disney.wdpro.eservices_ui.commons.domain;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ProfileUserInfoManager_Factory implements tk0.e<ProfileUserInfoManager> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<ProfileManager> profileManagerProvider;

    private ProfileUserInfoManager_Factory(j<com.disney.wdpro.httpclient.authentication.f> jVar, j<ProfileManager> jVar2, j<o> jVar3) {
        this.authenticationManagerProvider = jVar;
        this.profileManagerProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static ProfileUserInfoManager_Factory create(j<com.disney.wdpro.httpclient.authentication.f> jVar, j<ProfileManager> jVar2, j<o> jVar3) {
        return new ProfileUserInfoManager_Factory(jVar, jVar2, jVar3);
    }

    public static ProfileUserInfoManager newInstance(com.disney.wdpro.httpclient.authentication.f fVar, sk0.a<ProfileManager> aVar, o oVar) {
        return new ProfileUserInfoManager(fVar, aVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileUserInfoManager m32get() {
        return newInstance((com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), tk0.d.c(this.profileManagerProvider), (o) this.crashHelperProvider.get());
    }
}

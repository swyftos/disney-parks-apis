package com.disney.wdpro.service.business;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.o;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class UserApiClientImpl_Factory implements tk0.e<UserApiClientImpl> {
    private final j<AgeBandManager> ageBandManagerProvider;
    private final j<k> analyticsHelperProvider;
    private final j<com.disney.wdpro.httpclient.authentication.a> authConfigProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final j<ProfileEnvironment> environmentProvider;
    private final j<y> httpApiClientProvider;
    private final j<l> httpClientProvider;
    private final j<x> timeProvider;
    private final j<o> userDataStorageProvider;

    private UserApiClientImpl_Factory(j<y> jVar, j<l> jVar2, j<ProfileEnvironment> jVar3, j<x> jVar4, j<com.disney.wdpro.httpclient.authentication.a> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6, j<com.disney.wdpro.httpclient.authentication.f> jVar7, j<k> jVar8, j<o> jVar9, j<AgeBandManager> jVar10) {
        this.httpApiClientProvider = jVar;
        this.httpClientProvider = jVar2;
        this.environmentProvider = jVar3;
        this.timeProvider = jVar4;
        this.authConfigProvider = jVar5;
        this.disneyLocaleProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.analyticsHelperProvider = jVar8;
        this.userDataStorageProvider = jVar9;
        this.ageBandManagerProvider = jVar10;
    }

    public static UserApiClientImpl_Factory create(j<y> jVar, j<l> jVar2, j<ProfileEnvironment> jVar3, j<x> jVar4, j<com.disney.wdpro.httpclient.authentication.a> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6, j<com.disney.wdpro.httpclient.authentication.f> jVar7, j<k> jVar8, j<o> jVar9, j<AgeBandManager> jVar10) {
        return new UserApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static UserApiClientImpl newInstance(y yVar, l lVar, ProfileEnvironment profileEnvironment, x xVar, com.disney.wdpro.httpclient.authentication.a aVar, com.disney.wdpro.commons.i18n.a aVar2, com.disney.wdpro.httpclient.authentication.f fVar, k kVar, o oVar, AgeBandManager ageBandManager) {
        return new UserApiClientImpl(yVar, lVar, profileEnvironment, xVar, aVar, aVar2, fVar, kVar, oVar, ageBandManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserApiClientImpl m56get() {
        return newInstance((y) this.httpApiClientProvider.get(), (l) this.httpClientProvider.get(), (ProfileEnvironment) this.environmentProvider.get(), (x) this.timeProvider.get(), (com.disney.wdpro.httpclient.authentication.a) this.authConfigProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (o) this.userDataStorageProvider.get(), (AgeBandManager) this.ageBandManagerProvider.get());
    }
}

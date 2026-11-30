package com.disney.wdpro.service.business;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.httpclient.authentication.AuthConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class UserApiClientImpl_Factory implements jm0.e<UserApiClientImpl> {
    private final j<AgeBandManager> ageBandManagerProvider;
    private final j<k> analyticsHelperProvider;
    private final j<AuthConfig> authConfigProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final j<ProfileEnvironment> environmentProvider;
    private final j<x> httpApiClientProvider;
    private final j<l> httpClientProvider;
    private final j<com.disney.wdpro.commons.x> timeProvider;
    private final j<UserDataStorage> userDataStorageProvider;

    private UserApiClientImpl_Factory(j<x> jVar, j<l> jVar2, j<ProfileEnvironment> jVar3, j<com.disney.wdpro.commons.x> jVar4, j<AuthConfig> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6, j<AuthenticationManager> jVar7, j<k> jVar8, j<UserDataStorage> jVar9, j<AgeBandManager> jVar10) {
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

    public static UserApiClientImpl_Factory create(j<x> jVar, j<l> jVar2, j<ProfileEnvironment> jVar3, j<com.disney.wdpro.commons.x> jVar4, j<AuthConfig> jVar5, j<com.disney.wdpro.commons.i18n.a> jVar6, j<AuthenticationManager> jVar7, j<k> jVar8, j<UserDataStorage> jVar9, j<AgeBandManager> jVar10) {
        return new UserApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static UserApiClientImpl newInstance(x xVar, l lVar, ProfileEnvironment profileEnvironment, com.disney.wdpro.commons.x xVar2, AuthConfig authConfig, com.disney.wdpro.commons.i18n.a aVar, AuthenticationManager authenticationManager, k kVar, UserDataStorage userDataStorage, AgeBandManager ageBandManager) {
        return new UserApiClientImpl(xVar, lVar, profileEnvironment, xVar2, authConfig, aVar, authenticationManager, kVar, userDataStorage, ageBandManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserApiClientImpl m290get() {
        return newInstance((x) this.httpApiClientProvider.get(), (l) this.httpClientProvider.get(), (ProfileEnvironment) this.environmentProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (AuthConfig) this.authConfigProvider.get(), (com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (UserDataStorage) this.userDataStorageProvider.get(), (AgeBandManager) this.ageBandManagerProvider.get());
    }
}

package com.disney.wdpro.service.authentication;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class UserMinimumProfileProvider_Factory implements e<UserMinimumProfileProvider> {
    private final j<DisneyAccountManager> accountManagerProvider;
    private final j<k> analyticsHelperProvider;
    private final j<a> disneyLocaleProvider;
    private final j<l> httpApiClientProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<UserDataStorage> userDataStorageProvider;

    private UserMinimumProfileProvider_Factory(j<l> jVar, j<ProfileEnvironment> jVar2, j<a> jVar3, j<DisneyAccountManager> jVar4, j<k> jVar5, j<UserDataStorage> jVar6) {
        this.httpApiClientProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.accountManagerProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.userDataStorageProvider = jVar6;
    }

    public static UserMinimumProfileProvider_Factory create(j<l> jVar, j<ProfileEnvironment> jVar2, j<a> jVar3, j<DisneyAccountManager> jVar4, j<k> jVar5, j<UserDataStorage> jVar6) {
        return new UserMinimumProfileProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static UserMinimumProfileProvider newInstance(l lVar, ProfileEnvironment profileEnvironment, a aVar, DisneyAccountManager disneyAccountManager, k kVar, UserDataStorage userDataStorage) {
        return new UserMinimumProfileProvider(lVar, profileEnvironment, aVar, disneyAccountManager, kVar, userDataStorage);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserMinimumProfileProvider m281get() {
        return newInstance((l) this.httpApiClientProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (a) this.disneyLocaleProvider.get(), (DisneyAccountManager) this.accountManagerProvider.get(), (k) this.analyticsHelperProvider.get(), (UserDataStorage) this.userDataStorageProvider.get());
    }
}

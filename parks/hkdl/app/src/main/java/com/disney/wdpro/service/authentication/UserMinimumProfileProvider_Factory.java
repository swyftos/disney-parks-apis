package com.disney.wdpro.service.authentication;

import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dl0.e;
import dl0.j;
import so.a;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class UserMinimumProfileProvider_Factory implements e<UserMinimumProfileProvider> {
    private final j<DisneyAccountManager> accountManagerProvider;
    private final j<qm.j> analyticsHelperProvider;
    private final j<a> disneyLocaleProvider;
    private final j<l> httpApiClientProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<UserDataStorage> userDataStorageProvider;

    private UserMinimumProfileProvider_Factory(j<l> jVar, j<ProfileEnvironment> jVar2, j<a> jVar3, j<DisneyAccountManager> jVar4, j<qm.j> jVar5, j<UserDataStorage> jVar6) {
        this.httpApiClientProvider = jVar;
        this.profileEnvironmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.accountManagerProvider = jVar4;
        this.analyticsHelperProvider = jVar5;
        this.userDataStorageProvider = jVar6;
    }

    public static UserMinimumProfileProvider_Factory create(j<l> jVar, j<ProfileEnvironment> jVar2, j<a> jVar3, j<DisneyAccountManager> jVar4, j<qm.j> jVar5, j<UserDataStorage> jVar6) {
        return new UserMinimumProfileProvider_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static UserMinimumProfileProvider newInstance(l lVar, ProfileEnvironment profileEnvironment, a aVar, DisneyAccountManager disneyAccountManager, qm.j jVar, UserDataStorage userDataStorage) {
        return new UserMinimumProfileProvider(lVar, profileEnvironment, aVar, disneyAccountManager, jVar, userDataStorage);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserMinimumProfileProvider m79get() {
        return newInstance((l) this.httpApiClientProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (a) this.disneyLocaleProvider.get(), (DisneyAccountManager) this.accountManagerProvider.get(), (qm.j) this.analyticsHelperProvider.get(), (UserDataStorage) this.userDataStorageProvider.get());
    }
}

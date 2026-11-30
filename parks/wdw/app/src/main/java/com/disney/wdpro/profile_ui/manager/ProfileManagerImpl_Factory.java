package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes23.dex */
public final class ProfileManagerImpl_Factory implements jm0.e<ProfileManagerImpl> {
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<AgeBandManager> ageBandManagerProvider;
    private final j<k> analyticsHelperProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<InvocationCache> cacheProvider;
    private final j<l0> coroutineDispatcherProvider;
    private final j<IdentityManager> identityManagerProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<PaymentApiClient> paymentApiClientProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<ProfileManagerAsyncApiCalls> profileManagerAsyncApiCallsProvider;
    private final j<UserApiClient> userApiClientProvider;
    private final j<UserDataStorage> userDataStorageProvider;

    private ProfileManagerImpl_Factory(j<ProfileManagerAsyncApiCalls> jVar, j<UserApiClient> jVar2, j<PaymentApiClient> jVar3, j<AuthenticationManager> jVar4, j<IdentityManager> jVar5, j<InvocationCache> jVar6, j<AffiliationsCache> jVar7, j<n> jVar8, j<UserDataStorage> jVar9, j<k> jVar10, j<ProfileEnvironment> jVar11, j<AgeBandManager> jVar12, j<l0> jVar13) {
        this.profileManagerAsyncApiCallsProvider = jVar;
        this.userApiClientProvider = jVar2;
        this.paymentApiClientProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.identityManagerProvider = jVar5;
        this.cacheProvider = jVar6;
        this.affiliationsCacheProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
        this.userDataStorageProvider = jVar9;
        this.analyticsHelperProvider = jVar10;
        this.profileEnvironmentProvider = jVar11;
        this.ageBandManagerProvider = jVar12;
        this.coroutineDispatcherProvider = jVar13;
    }

    public static ProfileManagerImpl_Factory create(j<ProfileManagerAsyncApiCalls> jVar, j<UserApiClient> jVar2, j<PaymentApiClient> jVar3, j<AuthenticationManager> jVar4, j<IdentityManager> jVar5, j<InvocationCache> jVar6, j<AffiliationsCache> jVar7, j<n> jVar8, j<UserDataStorage> jVar9, j<k> jVar10, j<ProfileEnvironment> jVar11, j<AgeBandManager> jVar12, j<l0> jVar13) {
        return new ProfileManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static ProfileManagerImpl newInstance(ProfileManagerAsyncApiCalls profileManagerAsyncApiCalls, UserApiClient userApiClient, PaymentApiClient paymentApiClient, AuthenticationManager authenticationManager, IdentityManager identityManager, InvocationCache invocationCache, AffiliationsCache affiliationsCache, n nVar, UserDataStorage userDataStorage, k kVar, ProfileEnvironment profileEnvironment, AgeBandManager ageBandManager, l0 l0Var) {
        return new ProfileManagerImpl(profileManagerAsyncApiCalls, userApiClient, paymentApiClient, authenticationManager, identityManager, invocationCache, affiliationsCache, nVar, userDataStorage, kVar, profileEnvironment, ageBandManager, l0Var);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileManagerImpl m535get() {
        return newInstance((ProfileManagerAsyncApiCalls) this.profileManagerAsyncApiCallsProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (PaymentApiClient) this.paymentApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (IdentityManager) this.identityManagerProvider.get(), (InvocationCache) this.cacheProvider.get(), (AffiliationsCache) this.affiliationsCacheProvider.get(), (n) this.parkAppConfigurationProvider.get(), (UserDataStorage) this.userDataStorageProvider.get(), (k) this.analyticsHelperProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (AgeBandManager) this.ageBandManagerProvider.get(), (l0) this.coroutineDispatcherProvider.get());
    }
}

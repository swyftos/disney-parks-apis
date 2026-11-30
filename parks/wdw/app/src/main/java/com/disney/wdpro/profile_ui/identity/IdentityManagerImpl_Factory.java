package com.disney.wdpro.profile_ui.identity;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.midichlorian.InvocationCache;
import com.disney.wdpro.profile_ui.authentication.OAuthNotifier;
import com.disney.wdpro.profile_ui.model.AffiliationsCache;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.squareup.otto.StickyEventBus;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class IdentityManagerImpl_Factory implements e<IdentityManagerImpl> {
    private final j<AffiliationsCache> affiliationsCacheProvider;
    private final j<k> analyticsHelperProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<IdentityClient> identityClientProvider;
    private final j<InvocationCache> invocationCacheProvider;
    private final j<ProfileNewRelicLogger> newRelicLoggerProvider;
    private final j<OAuthNotifier> oAuthNotifierProvider;
    private final j<UserDataStorage> userDataStorageProvider;

    private IdentityManagerImpl_Factory(j<IdentityClient> jVar, j<AuthenticationManager> jVar2, j<StickyEventBus> jVar3, j<OAuthNotifier> jVar4, j<AffiliationsCache> jVar5, j<InvocationCache> jVar6, j<UserDataStorage> jVar7, j<k> jVar8, j<ProfileNewRelicLogger> jVar9) {
        this.identityClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.busProvider = jVar3;
        this.oAuthNotifierProvider = jVar4;
        this.affiliationsCacheProvider = jVar5;
        this.invocationCacheProvider = jVar6;
        this.userDataStorageProvider = jVar7;
        this.analyticsHelperProvider = jVar8;
        this.newRelicLoggerProvider = jVar9;
    }

    public static IdentityManagerImpl_Factory create(j<IdentityClient> jVar, j<AuthenticationManager> jVar2, j<StickyEventBus> jVar3, j<OAuthNotifier> jVar4, j<AffiliationsCache> jVar5, j<InvocationCache> jVar6, j<UserDataStorage> jVar7, j<k> jVar8, j<ProfileNewRelicLogger> jVar9) {
        return new IdentityManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static IdentityManagerImpl newInstance(IdentityClient identityClient, AuthenticationManager authenticationManager, StickyEventBus stickyEventBus, OAuthNotifier oAuthNotifier, AffiliationsCache affiliationsCache, InvocationCache invocationCache, UserDataStorage userDataStorage, k kVar, ProfileNewRelicLogger profileNewRelicLogger) {
        return new IdentityManagerImpl(identityClient, authenticationManager, stickyEventBus, oAuthNotifier, affiliationsCache, invocationCache, userDataStorage, kVar, profileNewRelicLogger);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IdentityManagerImpl m525get() {
        return newInstance((IdentityClient) this.identityClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (StickyEventBus) this.busProvider.get(), (OAuthNotifier) this.oAuthNotifierProvider.get(), (AffiliationsCache) this.affiliationsCacheProvider.get(), (InvocationCache) this.invocationCacheProvider.get(), (UserDataStorage) this.userDataStorageProvider.get(), (k) this.analyticsHelperProvider.get(), (ProfileNewRelicLogger) this.newRelicLoggerProvider.get());
    }
}

package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendApiClientImpl_Factory implements e<FriendApiClientImpl> {
    private final j<AuthEnvironment> authEnvProvider;
    private final j<AuthenticationManager> authManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<x> clientProvider;
    private final j<FriendEnvironment> friendEnvProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<com.disney.wdpro.commons.x> timeProvider;
    private final j<XIdProvider> xidProvider;

    private FriendApiClientImpl_Factory(j<AuthenticationManager> jVar, j<x> jVar2, j<XIdProvider> jVar3, j<AuthEnvironment> jVar4, j<FriendEnvironment> jVar5, j<AvatarApiClient> jVar6, j<com.disney.wdpro.commons.x> jVar7, j<n> jVar8) {
        this.authManagerProvider = jVar;
        this.clientProvider = jVar2;
        this.xidProvider = jVar3;
        this.authEnvProvider = jVar4;
        this.friendEnvProvider = jVar5;
        this.avatarApiClientProvider = jVar6;
        this.timeProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
    }

    public static FriendApiClientImpl_Factory create(j<AuthenticationManager> jVar, j<x> jVar2, j<XIdProvider> jVar3, j<AuthEnvironment> jVar4, j<FriendEnvironment> jVar5, j<AvatarApiClient> jVar6, j<com.disney.wdpro.commons.x> jVar7, j<n> jVar8) {
        return new FriendApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static FriendApiClientImpl newInstance(AuthenticationManager authenticationManager, x xVar, XIdProvider xIdProvider, AuthEnvironment authEnvironment, FriendEnvironment friendEnvironment, AvatarApiClient avatarApiClient, com.disney.wdpro.commons.x xVar2, n nVar) {
        return new FriendApiClientImpl(authenticationManager, xVar, xIdProvider, authEnvironment, friendEnvironment, avatarApiClient, xVar2, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendApiClientImpl m169get() {
        return newInstance((AuthenticationManager) this.authManagerProvider.get(), (x) this.clientProvider.get(), (XIdProvider) this.xidProvider.get(), (AuthEnvironment) this.authEnvProvider.get(), (FriendEnvironment) this.friendEnvProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}

package com.disney.wdpro.family_and_friends_ui.manager;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendManagerImpl_Factory implements e<FriendManagerImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<FriendApiClient> friendApiClientProvider;
    private final j<x> timeProvider;
    private final j<XIdProvider> xidProvider;

    private FriendManagerImpl_Factory(j<FriendApiClient> jVar, j<AuthenticationManager> jVar2, j<XIdProvider> jVar3, j<x> jVar4, j<AvatarApiClient> jVar5) {
        this.friendApiClientProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.xidProvider = jVar3;
        this.timeProvider = jVar4;
        this.avatarApiClientProvider = jVar5;
    }

    public static FriendManagerImpl_Factory create(j<FriendApiClient> jVar, j<AuthenticationManager> jVar2, j<XIdProvider> jVar3, j<x> jVar4, j<AvatarApiClient> jVar5) {
        return new FriendManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static FriendManagerImpl newInstance(FriendApiClient friendApiClient, AuthenticationManager authenticationManager, XIdProvider xIdProvider, x xVar, AvatarApiClient avatarApiClient) {
        return new FriendManagerImpl(friendApiClient, authenticationManager, xIdProvider, xVar, avatarApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendManagerImpl m113get() {
        return newInstance((FriendApiClient) this.friendApiClientProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (XIdProvider) this.xidProvider.get(), (x) this.timeProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get());
    }
}

package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.friendsservices.XIdProvider;
import com.disney.wdpro.httpclient.authentication.b;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class FriendApiClientImpl_Factory implements e<FriendApiClientImpl> {
    private final j<b> authEnvProvider;
    private final j<f> authManagerProvider;
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<y> clientProvider;
    private final j<FriendEnvironment> friendEnvProvider;
    private final j<n> parkAppConfigurationProvider;
    private final j<x> timeProvider;
    private final j<XIdProvider> xidProvider;

    private FriendApiClientImpl_Factory(j<f> jVar, j<y> jVar2, j<XIdProvider> jVar3, j<b> jVar4, j<FriendEnvironment> jVar5, j<AvatarApiClient> jVar6, j<x> jVar7, j<n> jVar8) {
        this.authManagerProvider = jVar;
        this.clientProvider = jVar2;
        this.xidProvider = jVar3;
        this.authEnvProvider = jVar4;
        this.friendEnvProvider = jVar5;
        this.avatarApiClientProvider = jVar6;
        this.timeProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
    }

    public static FriendApiClientImpl_Factory create(j<f> jVar, j<y> jVar2, j<XIdProvider> jVar3, j<b> jVar4, j<FriendEnvironment> jVar5, j<AvatarApiClient> jVar6, j<x> jVar7, j<n> jVar8) {
        return new FriendApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static FriendApiClientImpl newInstance(f fVar, y yVar, XIdProvider xIdProvider, b bVar, FriendEnvironment friendEnvironment, AvatarApiClient avatarApiClient, x xVar, n nVar) {
        return new FriendApiClientImpl(fVar, yVar, xIdProvider, bVar, friendEnvironment, avatarApiClient, xVar, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendApiClientImpl m10get() {
        return newInstance((f) this.authManagerProvider.get(), (y) this.clientProvider.get(), (XIdProvider) this.xidProvider.get(), (b) this.authEnvProvider.get(), (FriendEnvironment) this.friendEnvProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (x) this.timeProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}

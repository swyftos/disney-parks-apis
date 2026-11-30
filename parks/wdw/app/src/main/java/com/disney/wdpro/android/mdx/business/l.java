package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.UserApiClient;

/* JADX INFO: loaded from: classes32.dex */
public final class l implements jm0.e<k> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<FriendApiClient> friendApiClientProvider;
    private final jm0.j<UserApiClient> newUserApiClientProvider;

    private l(jm0.j<AuthenticationManager> jVar, jm0.j<UserApiClient> jVar2, jm0.j<FriendApiClient> jVar3) {
        this.authenticationManagerProvider = jVar;
        this.newUserApiClientProvider = jVar2;
        this.friendApiClientProvider = jVar3;
    }

    public static l a(jm0.j<AuthenticationManager> jVar, jm0.j<UserApiClient> jVar2, jm0.j<FriendApiClient> jVar3) {
        return new l(jVar, jVar2, jVar3);
    }

    public static k c(AuthenticationManager authenticationManager, UserApiClient userApiClient, FriendApiClient friendApiClient) {
        return new k(authenticationManager, userApiClient, friendApiClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get(), (UserApiClient) this.newUserApiClientProvider.get(), (FriendApiClient) this.friendApiClientProvider.get());
    }
}

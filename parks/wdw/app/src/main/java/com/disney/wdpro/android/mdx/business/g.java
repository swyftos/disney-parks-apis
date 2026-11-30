package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;

/* JADX INFO: loaded from: classes32.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<AvatarApiClient> avatarApiClientProvider;
    private final jm0.j<FriendApiClient> friendApiClientProvider;

    private g(jm0.j<FriendApiClient> jVar, jm0.j<AvatarApiClient> jVar2) {
        this.friendApiClientProvider = jVar;
        this.avatarApiClientProvider = jVar2;
    }

    public static g a(jm0.j<FriendApiClient> jVar, jm0.j<AvatarApiClient> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(FriendApiClient friendApiClient, AvatarApiClient avatarApiClient) {
        return new f(friendApiClient, avatarApiClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((FriendApiClient) this.friendApiClientProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get());
    }
}

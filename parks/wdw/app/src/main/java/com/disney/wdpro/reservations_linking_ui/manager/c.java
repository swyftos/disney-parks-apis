package com.disney.wdpro.reservations_linking_ui.manager;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import jm0.j;

/* JADX INFO: loaded from: classes26.dex */
public final class c implements jm0.e<b> {
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<FriendApiClient> friendApiClientProvider;

    private c(j<FriendApiClient> jVar, j<AvatarApiClient> jVar2) {
        this.friendApiClientProvider = jVar;
        this.avatarApiClientProvider = jVar2;
    }

    public static c a(j<FriendApiClient> jVar, j<AvatarApiClient> jVar2) {
        return new c(jVar, jVar2);
    }

    public static b c(FriendApiClient friendApiClient, AvatarApiClient avatarApiClient) {
        return new b(friendApiClient, avatarApiClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((FriendApiClient) this.friendApiClientProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get());
    }
}

package com.disney.wdpro.android.mdx.business;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;

/* JADX INFO: loaded from: classes32.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<AvatarApiClient> avatarApiClientProvider;

    private d(jm0.j<AvatarApiClient> jVar) {
        this.avatarApiClientProvider = jVar;
    }

    public static d a(jm0.j<AvatarApiClient> jVar) {
        return new d(jVar);
    }

    public static c c(AvatarApiClient avatarApiClient) {
        return new c(avatarApiClient);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((AvatarApiClient) this.avatarApiClientProvider.get());
    }
}

package com.disney.wdpro.dine.mvvm.common.util;

import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class AvatarUtil_Factory implements e<AvatarUtil> {
    private final j<AvatarApiClient> avatarApiClientProvider;

    private AvatarUtil_Factory(j<AvatarApiClient> jVar) {
        this.avatarApiClientProvider = jVar;
    }

    public static AvatarUtil_Factory create(j<AvatarApiClient> jVar) {
        return new AvatarUtil_Factory(jVar);
    }

    public static AvatarUtil newInstance(AvatarApiClient avatarApiClient) {
        return new AvatarUtil(avatarApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AvatarUtil m329get() {
        return newInstance((AvatarApiClient) this.avatarApiClientProvider.get());
    }
}

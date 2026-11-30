package com.disney.wdpro.commercecheckout.util;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.service.business.UserApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CommerceCheckoutAvatarLoaderImpl_Factory implements e<CommerceCheckoutAvatarLoaderImpl> {
    private final j<n> parkAppConfigurationProvider;
    private final j<UserApiClient> userApiClientProvider;

    private CommerceCheckoutAvatarLoaderImpl_Factory(j<UserApiClient> jVar, j<n> jVar2) {
        this.userApiClientProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static CommerceCheckoutAvatarLoaderImpl_Factory create(j<UserApiClient> jVar, j<n> jVar2) {
        return new CommerceCheckoutAvatarLoaderImpl_Factory(jVar, jVar2);
    }

    public static CommerceCheckoutAvatarLoaderImpl newInstance(UserApiClient userApiClient, n nVar) {
        return new CommerceCheckoutAvatarLoaderImpl(userApiClient, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommerceCheckoutAvatarLoaderImpl m58get() {
        return newInstance((UserApiClient) this.userApiClientProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}

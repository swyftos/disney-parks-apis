package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.service.model.ProfileEnvironment;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class FriendsAndFamilyApiClientImpl_Factory implements tk0.e<FriendsAndFamilyApiClientImpl> {
    private final j<ProfileEnvironment> environmentProvider;
    private final j<y> httpApiClientProvider;

    private FriendsAndFamilyApiClientImpl_Factory(j<y> jVar, j<ProfileEnvironment> jVar2) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static FriendsAndFamilyApiClientImpl_Factory create(j<y> jVar, j<ProfileEnvironment> jVar2) {
        return new FriendsAndFamilyApiClientImpl_Factory(jVar, jVar2);
    }

    public static FriendsAndFamilyApiClientImpl newInstance(y yVar, ProfileEnvironment profileEnvironment) {
        return new FriendsAndFamilyApiClientImpl(yVar, profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyApiClientImpl m50get() {
        return newInstance((y) this.httpApiClientProvider.get(), (ProfileEnvironment) this.environmentProvider.get());
    }
}

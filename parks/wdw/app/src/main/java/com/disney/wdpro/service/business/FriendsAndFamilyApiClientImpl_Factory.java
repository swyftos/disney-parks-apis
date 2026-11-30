package com.disney.wdpro.service.business;

import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class FriendsAndFamilyApiClientImpl_Factory implements jm0.e<FriendsAndFamilyApiClientImpl> {
    private final j<ProfileEnvironment> environmentProvider;
    private final j<x> httpApiClientProvider;

    private FriendsAndFamilyApiClientImpl_Factory(j<x> jVar, j<ProfileEnvironment> jVar2) {
        this.httpApiClientProvider = jVar;
        this.environmentProvider = jVar2;
    }

    public static FriendsAndFamilyApiClientImpl_Factory create(j<x> jVar, j<ProfileEnvironment> jVar2) {
        return new FriendsAndFamilyApiClientImpl_Factory(jVar, jVar2);
    }

    public static FriendsAndFamilyApiClientImpl newInstance(x xVar, ProfileEnvironment profileEnvironment) {
        return new FriendsAndFamilyApiClientImpl(xVar, profileEnvironment);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FriendsAndFamilyApiClientImpl m284get() {
        return newInstance((x) this.httpApiClientProvider.get(), (ProfileEnvironment) this.environmentProvider.get());
    }
}

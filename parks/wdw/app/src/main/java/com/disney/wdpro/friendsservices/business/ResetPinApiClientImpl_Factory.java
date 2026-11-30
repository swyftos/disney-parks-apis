package com.disney.wdpro.friendsservices.business;

import com.disney.wdpro.friendsservices.FriendEnvironment;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class ResetPinApiClientImpl_Factory implements e<ResetPinApiClientImpl> {
    private final j<x> clientProvider;
    private final j<FriendEnvironment> friendEnvironmentProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;

    private ResetPinApiClientImpl_Factory(j<ProfileEnvironment> jVar, j<FriendEnvironment> jVar2, j<x> jVar3) {
        this.profileEnvironmentProvider = jVar;
        this.friendEnvironmentProvider = jVar2;
        this.clientProvider = jVar3;
    }

    public static ResetPinApiClientImpl_Factory create(j<ProfileEnvironment> jVar, j<FriendEnvironment> jVar2, j<x> jVar3) {
        return new ResetPinApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static ResetPinApiClientImpl newInstance(ProfileEnvironment profileEnvironment, FriendEnvironment friendEnvironment, x xVar) {
        return new ResetPinApiClientImpl(profileEnvironment, friendEnvironment, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResetPinApiClientImpl m172get() {
        return newInstance((ProfileEnvironment) this.profileEnvironmentProvider.get(), (FriendEnvironment) this.friendEnvironmentProvider.get(), (x) this.clientProvider.get());
    }
}

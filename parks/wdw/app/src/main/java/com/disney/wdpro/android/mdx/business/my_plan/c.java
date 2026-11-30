package com.disney.wdpro.android.mdx.business.my_plan;

import android.content.Context;
import com.disney.wdpro.friendsservices.business.AvatarApiClient;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.service.model.ProfileEnvironment;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes32.dex */
public final class c implements jm0.e<b> {
    private final j<AvatarApiClient> avatarApiClientProvider;
    private final j<x> clientProvider;
    private final j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final j<Context> contextProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<ProfileEnvironment> profileEnvironmentProvider;
    private final j<com.disney.wdpro.commons.x> timeProvider;

    private c(j<Context> jVar, j<x> jVar2, j<AvatarApiClient> jVar3, j<com.disney.wdpro.commons.j> jVar4, j<ProfileEnvironment> jVar5, j<m> jVar6, j<com.disney.wdpro.commons.x> jVar7) {
        this.contextProvider = jVar;
        this.clientProvider = jVar2;
        this.avatarApiClientProvider = jVar3;
        this.commonsEnvironmentProvider = jVar4;
        this.profileEnvironmentProvider = jVar5;
        this.facilityRepositoryProvider = jVar6;
        this.timeProvider = jVar7;
    }

    public static c a(j<Context> jVar, j<x> jVar2, j<AvatarApiClient> jVar3, j<com.disney.wdpro.commons.j> jVar4, j<ProfileEnvironment> jVar5, j<m> jVar6, j<com.disney.wdpro.commons.x> jVar7) {
        return new c(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static b c(Context context, x xVar, AvatarApiClient avatarApiClient, com.disney.wdpro.commons.j jVar, ProfileEnvironment profileEnvironment, m mVar) {
        return new b(context, xVar, avatarApiClient, jVar, profileEnvironment, mVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        b bVarC = c((Context) this.contextProvider.get(), (x) this.clientProvider.get(), (AvatarApiClient) this.avatarApiClientProvider.get(), (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (m) this.facilityRepositoryProvider.get());
        d.a(bVarC, (com.disney.wdpro.commons.x) this.timeProvider.get());
        return bVarC;
    }
}

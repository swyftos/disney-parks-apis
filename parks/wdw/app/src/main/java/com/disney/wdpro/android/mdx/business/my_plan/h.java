package com.disney.wdpro.android.mdx.business.my_plan;

import com.disney.wdpro.friendsservices.business.FriendApiClient;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes32.dex */
public final class h implements jm0.e<g> {
    private final j<m> facilityRepositoryProvider;
    private final j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final j<FriendApiClient> friendApiClientProvider;
    private final j<a> myPlanApiClientProvider;

    private h(j<a> jVar, j<FriendApiClient> jVar2, j<m> jVar3, j<com.disney.wdpro.facilityui.manager.m> jVar4) {
        this.myPlanApiClientProvider = jVar;
        this.friendApiClientProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facilityTypeContainerProvider = jVar4;
    }

    public static h a(j<a> jVar, j<FriendApiClient> jVar2, j<m> jVar3, j<com.disney.wdpro.facilityui.manager.m> jVar4) {
        return new h(jVar, jVar2, jVar3, jVar4);
    }

    public static g c(a aVar, FriendApiClient friendApiClient, m mVar, com.disney.wdpro.facilityui.manager.m mVar2) {
        return new g(aVar, friendApiClient, mVar, mVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((a) this.myPlanApiClientProvider.get(), (FriendApiClient) this.friendApiClientProvider.get(), (m) this.facilityRepositoryProvider.get(), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get());
    }
}

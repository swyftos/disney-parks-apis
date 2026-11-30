package com.disney.wdpro.reservations_linking_ui.manager;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.FriendApiClient;
import com.disney.wdpro.service.business.dining.DiningApiClient;
import jm0.j;
import oo.m;
import s60.k;

/* JADX INFO: loaded from: classes26.dex */
public final class f implements jm0.e<e> {
    private final j<k> configurationProvider;
    private final j<DiningApiClient> diningApiClientProvider;
    private final j<m> facilityRepositoryProvider;
    private final j<FriendApiClient> friendApiClientProvider;
    private final j<y60.a> reservationApiClientProvider;
    private final j<x> timeProvider;
    private final j<y60.d> userApiClientProvider;
    private final j<Vendomatic> vendomaticProvider;

    private f(j<y60.a> jVar, j<FriendApiClient> jVar2, j<y60.d> jVar3, j<x> jVar4, j<m> jVar5, j<DiningApiClient> jVar6, j<k> jVar7, j<Vendomatic> jVar8) {
        this.reservationApiClientProvider = jVar;
        this.friendApiClientProvider = jVar2;
        this.userApiClientProvider = jVar3;
        this.timeProvider = jVar4;
        this.facilityRepositoryProvider = jVar5;
        this.diningApiClientProvider = jVar6;
        this.configurationProvider = jVar7;
        this.vendomaticProvider = jVar8;
    }

    public static f a(j<y60.a> jVar, j<FriendApiClient> jVar2, j<y60.d> jVar3, j<x> jVar4, j<m> jVar5, j<DiningApiClient> jVar6, j<k> jVar7, j<Vendomatic> jVar8) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static e c(y60.a aVar, FriendApiClient friendApiClient, y60.d dVar, x xVar, m mVar, DiningApiClient diningApiClient, k kVar, Vendomatic vendomatic) {
        return new e(aVar, friendApiClient, dVar, xVar, mVar, diningApiClient, kVar, vendomatic);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((y60.a) this.reservationApiClientProvider.get(), (FriendApiClient) this.friendApiClientProvider.get(), (y60.d) this.userApiClientProvider.get(), (x) this.timeProvider.get(), (m) this.facilityRepositoryProvider.get(), (DiningApiClient) this.diningApiClientProvider.get(), (k) this.configurationProvider.get(), (Vendomatic) this.vendomaticProvider.get());
    }
}

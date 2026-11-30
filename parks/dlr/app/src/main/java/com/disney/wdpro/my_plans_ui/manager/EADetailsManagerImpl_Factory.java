package com.disney.wdpro.my_plans_ui.manager;

import android.content.Context;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.friendsservices.business.AvatarApiClientImpl;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.itinerary_cache.domain.interactor.ItineraryCacheApiClient;
import com.disney.wdpro.service.business.DestinationCode;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class EADetailsManagerImpl_Factory implements e<EADetailsManagerImpl> {
    private final j<a> appVersionUtilsProvider;
    private final j<AvatarApiClientImpl> avatarApiClientImplProvider;
    private final j<ItineraryCacheApiClient> cacheApiClientProvider;
    private final j<Context> contextProvider;
    private final j<DestinationCode> destinationCodeProvider;
    private final j<MyPlansRepository> myPlansRepositoryProvider;
    private final j<x> timeProvider;

    private EADetailsManagerImpl_Factory(j<Context> jVar, j<ItineraryCacheApiClient> jVar2, j<AvatarApiClientImpl> jVar3, j<DestinationCode> jVar4, j<MyPlansRepository> jVar5, j<x> jVar6, j<a> jVar7) {
        this.contextProvider = jVar;
        this.cacheApiClientProvider = jVar2;
        this.avatarApiClientImplProvider = jVar3;
        this.destinationCodeProvider = jVar4;
        this.myPlansRepositoryProvider = jVar5;
        this.timeProvider = jVar6;
        this.appVersionUtilsProvider = jVar7;
    }

    public static EADetailsManagerImpl_Factory create(j<Context> jVar, j<ItineraryCacheApiClient> jVar2, j<AvatarApiClientImpl> jVar3, j<DestinationCode> jVar4, j<MyPlansRepository> jVar5, j<x> jVar6, j<a> jVar7) {
        return new EADetailsManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static EADetailsManagerImpl newInstance(Context context, ItineraryCacheApiClient itineraryCacheApiClient, AvatarApiClientImpl avatarApiClientImpl, DestinationCode destinationCode, MyPlansRepository myPlansRepository, x xVar, a aVar) {
        return new EADetailsManagerImpl(context, itineraryCacheApiClient, avatarApiClientImpl, destinationCode, myPlansRepository, xVar, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public EADetailsManagerImpl m265get() {
        return newInstance((Context) this.contextProvider.get(), (ItineraryCacheApiClient) this.cacheApiClientProvider.get(), (AvatarApiClientImpl) this.avatarApiClientImplProvider.get(), (DestinationCode) this.destinationCodeProvider.get(), (MyPlansRepository) this.myPlansRepositoryProvider.get(), (x) this.timeProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}

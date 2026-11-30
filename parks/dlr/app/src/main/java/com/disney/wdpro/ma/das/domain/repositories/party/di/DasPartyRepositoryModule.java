package com.disney.wdpro.ma.das.domain.repositories.party.di;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.cache.primary.DasSelectedPartyCache;
import com.disney.wdpro.ma.das.domain.cache.primary.DasSharedPrefsSelectedPartyCache;
import com.disney.wdpro.ma.das.domain.repositories.party.DasDefaultGuestImageAssetHelper;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepository;
import com.disney.wdpro.ma.das.domain.repositories.party.DasPartyRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/party/di/DasPartyRepositoryModule;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "providesPartyRepository", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepository;", "partyRepositoryImpl", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasPartyRepositoryImpl;", "providesSelectedPartyCache", "Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;", "selectedPartyCache", "Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSharedPrefsSelectedPartyCache;", "provideOrionImageAssetHelper", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasGuestImageAssetHelper;", "defaultImageAssetHelper", "Lcom/disney/wdpro/ma/das/domain/repositories/party/DasDefaultGuestImageAssetHelper;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPartyRepositoryModule {
    @NotNull
    public final DasGuestImageAssetHelper provideOrionImageAssetHelper(@NotNull DasDefaultGuestImageAssetHelper defaultImageAssetHelper) {
        Intrinsics.checkNotNullParameter(defaultImageAssetHelper, "defaultImageAssetHelper");
        return defaultImageAssetHelper;
    }

    @NotNull
    public final DasPartyRepository providesPartyRepository(@NotNull DasPartyRepositoryImpl partyRepositoryImpl) {
        Intrinsics.checkNotNullParameter(partyRepositoryImpl, "partyRepositoryImpl");
        return partyRepositoryImpl;
    }

    @NotNull
    public final DasSelectedPartyCache providesSelectedPartyCache(@NotNull DasSharedPrefsSelectedPartyCache selectedPartyCache) {
        Intrinsics.checkNotNullParameter(selectedPartyCache, "selectedPartyCache");
        return selectedPartyCache;
    }
}

package com.disney.wdpro.ma.orion.domain.repositories.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.WdwGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MADefaultEntitlementGuestDetailsProvider;
import com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/di/OrionItineraryCacheModule;", "", "<init>", "()V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;", "wdwGuestMapper", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;", "dlrGuestMapper", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "provideMAEntitlementGuestDetailsProvider$orion_domain_release", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;)Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "provideMAEntitlementGuestDetailsProvider", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionItineraryCacheModule {
    @NotNull
    public final MAEntitlementGuestDetailsProvider provideMAEntitlementGuestDetailsProvider$orion_domain_release(@NotNull n parkAppConfiguration, @NotNull WdwGuestToEntitlementGuestDetailsMapper wdwGuestMapper, @NotNull DlrGuestToEntitlementGuestDetailsMapper dlrGuestMapper) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(wdwGuestMapper, "wdwGuestMapper");
        Intrinsics.checkNotNullParameter(dlrGuestMapper, "dlrGuestMapper");
        return new MADefaultEntitlementGuestDetailsProvider(parkAppConfiguration, wdwGuestMapper, dlrGuestMapper);
    }
}

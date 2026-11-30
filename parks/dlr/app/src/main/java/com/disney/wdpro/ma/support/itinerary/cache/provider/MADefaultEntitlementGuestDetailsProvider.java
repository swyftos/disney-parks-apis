package com.disney.wdpro.ma.support.itinerary.cache.provider;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.DlrGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.mapper.WdwGuestToEntitlementGuestDetailsMapper;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAAbbreviatedEntitlementInfo;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MADefaultEntitlementGuestDetailsProvider;", "Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;", "wdwGuestMapper", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;", "dlrGuestMapper", "<init>", "(Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;)V", "Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAAbbreviatedEntitlementInfo;", "entitlementInfo", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guests", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "getEntitlementGuestDetails", "(Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAAbbreviatedEntitlementInfo;Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/WdwGuestToEntitlementGuestDetailsMapper;", "Lcom/disney/wdpro/ma/support/itinerary/cache/mapper/DlrGuestToEntitlementGuestDetailsMapper;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADefaultEntitlementGuestDetailsProvider implements MAEntitlementGuestDetailsProvider {

    @NotNull
    private final DlrGuestToEntitlementGuestDetailsMapper dlrGuestMapper;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final WdwGuestToEntitlementGuestDetailsMapper wdwGuestMapper;

    @Inject
    public MADefaultEntitlementGuestDetailsProvider(@NotNull n nVar, @NotNull WdwGuestToEntitlementGuestDetailsMapper wdwGuestToEntitlementGuestDetailsMapper, @NotNull DlrGuestToEntitlementGuestDetailsMapper dlrGuestToEntitlementGuestDetailsMapper) {
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(wdwGuestToEntitlementGuestDetailsMapper, "wdwGuestMapper");
        Intrinsics.checkNotNullParameter(dlrGuestToEntitlementGuestDetailsMapper, "dlrGuestMapper");
        this.parkAppConfiguration = nVar;
        this.wdwGuestMapper = wdwGuestToEntitlementGuestDetailsMapper;
        this.dlrGuestMapper = dlrGuestToEntitlementGuestDetailsMapper;
    }

    @Override // com.disney.wdpro.ma.support.itinerary.cache.provider.MAEntitlementGuestDetailsProvider
    @NotNull
    public List<MAEntitlementGuestDetails> getEntitlementGuestDetails(@NotNull MAAbbreviatedEntitlementInfo entitlementInfo, @NotNull List<? extends Guest> guests) {
        Intrinsics.checkNotNullParameter(entitlementInfo, "entitlementInfo");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode()) ? this.wdwGuestMapper.invoke(entitlementInfo, guests) : this.dlrGuestMapper.invoke(entitlementInfo, guests);
    }
}

package com.disney.wdpro.ma.support.itinerary.cache.provider;

import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.model.MAAbbreviatedEntitlementInfo;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/itinerary/cache/provider/MAEntitlementGuestDetailsProvider;", "", "getEntitlementGuestDetails", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "entitlementInfo", "Lcom/disney/wdpro/ma/support/itinerary/cache/model/MAAbbreviatedEntitlementInfo;", "guests", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "ma-itinerary_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAEntitlementGuestDetailsProvider {
    @NotNull
    List<MAEntitlementGuestDetails> getEntitlementGuestDetails(@NotNull MAAbbreviatedEntitlementInfo entitlementInfo, @NotNull List<? extends Guest> guests);
}

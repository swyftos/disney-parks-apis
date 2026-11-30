package com.disney.wdpro.recommender.ui.itinerary.usecase;

import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H¦\u0002¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;", "", "invoke", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/JamModifiableGuests;", "guestsId", "", "guests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public interface RecommenderGuestIdToJamModifiableGuestsUseCase {
    @NotNull
    List<JamModifiableGuests> invoke(@NotNull List<String> guestsId, @NotNull List<V3LinkedGuest> guests);
}

package com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory;

import com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.PamPurchasedPartyBookedStatusRowDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.pam_party_model.adapter.delegates.PamPurchasedPartyHeadingDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ShowPartyGuests;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam_party_model/view_factory/PamPurchasedPartyBookedStatusViewTypeProvider;", "", "<init>", "()V", "getShowPartyGuestHeadingViewType", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyHeadingDelegateAdapter$PamPurchasedPartyHeadingViewType;", "guestHeading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getShowPartyGuestViewType", "Lcom/disney/wdpro/ma/orion/ui/pam_party_model/adapter/delegates/PamPurchasedPartyBookedStatusRowDelegateAdapter$PamPurchasedPartyGuestsViewType;", "showPartyGuest", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedPartyBookedStatusViewTypeProvider {
    public static final int $stable = 0;

    @Inject
    public PamPurchasedPartyBookedStatusViewTypeProvider() {
    }

    @NotNull
    public final PamPurchasedPartyHeadingDelegateAdapter.PamPurchasedPartyHeadingViewType getShowPartyGuestHeadingViewType(@NotNull TextWithAccessibility guestHeading) {
        Intrinsics.checkNotNullParameter(guestHeading, "guestHeading");
        return new PamPurchasedPartyHeadingDelegateAdapter.PamPurchasedPartyHeadingViewType(guestHeading);
    }

    @NotNull
    public final PamPurchasedPartyBookedStatusRowDelegateAdapter.PamPurchasedPartyGuestsViewType getShowPartyGuestViewType(@NotNull ShowPartyGuests showPartyGuest) {
        Intrinsics.checkNotNullParameter(showPartyGuest, "showPartyGuest");
        return new PamPurchasedPartyBookedStatusRowDelegateAdapter.PamPurchasedPartyGuestsViewType(showPartyGuest);
    }
}

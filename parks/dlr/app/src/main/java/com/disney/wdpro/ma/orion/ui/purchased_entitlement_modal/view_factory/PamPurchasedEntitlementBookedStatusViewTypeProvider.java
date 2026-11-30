package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory;

import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.adapter.delegates.PamPurchasedEntitlementBookedStatusRowDelegateAdapter;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementBookedStatusViewTypeProvider;", "", "<init>", "()V", "getBookedStatusViewType", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/adapter/delegates/PamPurchasedEntitlementBookedStatusRowDelegateAdapter$PamPurchasedEntitlementBookingStatusViewType;", OppServicesCrashHelper.GROUP, "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/view_factory/PamPurchasedEntitlementModalBookedStatusGroup;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementBookedStatusViewTypeProvider {
    public static final int $stable = 0;

    @Inject
    public PamPurchasedEntitlementBookedStatusViewTypeProvider() {
    }

    @NotNull
    public final PamPurchasedEntitlementBookedStatusRowDelegateAdapter.PamPurchasedEntitlementBookingStatusViewType getBookedStatusViewType(@NotNull PamPurchasedEntitlementModalBookedStatusGroup group) {
        Intrinsics.checkNotNullParameter(group, OppServicesCrashHelper.GROUP);
        return new PamPurchasedEntitlementBookedStatusRowDelegateAdapter.PamPurchasedEntitlementBookingStatusViewType(group);
    }
}

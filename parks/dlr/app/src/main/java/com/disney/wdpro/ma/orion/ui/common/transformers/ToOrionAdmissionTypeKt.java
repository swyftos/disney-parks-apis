package com.disney.wdpro.ma.orion.ui.common.transformers;

import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toOrionAdmissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ToOrionAdmissionTypeKt {
    @NotNull
    public static final OrionAdmissionType toOrionAdmissionType(@Nullable MAEntitlementGuestDetails.MAEntitlementGuestTicketType mAEntitlementGuestTicketType) {
        if (Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Special.INSTANCE)) {
            return OrionAdmissionType.SPECIAL_EVENT;
        }
        if (!Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Ticket.INSTANCE) && Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass.INSTANCE)) {
            return OrionAdmissionType.PASS;
        }
        return OrionAdmissionType.TICKET;
    }
}

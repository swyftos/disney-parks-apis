package com.disney.wdpro.ma.detail.ui.detail.mappers;

import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuest;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToMAEntitlementPartyGuest;", "", "guestNameFormatter", "Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;)V", "invoke", "Lcom/disney/wdpro/ma/detail/ui/cancel/choose_party/model/MAEntitlementPartyGuest;", "guest", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class EntitlementGuestDetailsToMAEntitlementPartyGuest {

    @NotNull
    private final GuestNameFormatter guestNameFormatter;

    @Inject
    public EntitlementGuestDetailsToMAEntitlementPartyGuest(@NotNull GuestNameFormatter guestNameFormatter) {
        Intrinsics.checkNotNullParameter(guestNameFormatter, "guestNameFormatter");
        this.guestNameFormatter = guestNameFormatter;
    }

    @Nullable
    public final MAEntitlementPartyGuest invoke(@NotNull EntitlementGuestDetails guest) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        String entitlementId = guest.getEntitlementId();
        if (entitlementId == null) {
            return null;
        }
        String fullName = this.guestNameFormatter.formatFullName(guest.getFirstName(), guest.getLastName(), guest.getActive(), guest.isRegistered(), guest.getMepSerialNumber(), guest.getGuestId());
        String guestId = guest.getGuestId();
        MAImageAssetType avatarImage = guest.getAvatarImage();
        Boolean active = guest.getActive();
        return new MAEntitlementPartyGuest(guestId, entitlementId, avatarImage, fullName, active != null ? active.booleanValue() : false, guest.getMepSerialNumber());
    }
}

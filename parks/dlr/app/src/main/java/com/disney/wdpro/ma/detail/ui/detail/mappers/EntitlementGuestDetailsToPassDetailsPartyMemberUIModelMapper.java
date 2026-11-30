package com.disney.wdpro.ma.detail.ui.detail.mappers;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSCommon;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.common.GuestNameFormatter;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.ui.detail.models.MAPassDetailsPartyMemberUIModel;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0086\u0002¢\u0006\u0002\u0010\u0012J#\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0016J9\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;", "", "guestNameFormatter", "Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "dynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDocument;", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "invoke", "Lcom/disney/wdpro/ma/detail/ui/detail/models/MAPassDetailsPartyMemberUIModel;", "guest", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;", "currentGuestIndex", "", "totalGuests", "usesAllowed", "(Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementGuestDetails;IILjava/lang/Integer;)Lcom/disney/wdpro/ma/detail/ui/detail/models/MAPassDetailsPartyMemberUIModel;", "getExperiencesInfo", "", "usesRemaining", "(Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "getContentDescription", "fullName", "(Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper {

    @NotNull
    private final MagicAccessDynamicData<MADetailCMSDocument> dynamicData;

    @NotNull
    private final GuestNameFormatter guestNameFormatter;

    @Inject
    public EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper(@NotNull GuestNameFormatter guestNameFormatter, @NotNull MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(guestNameFormatter, "guestNameFormatter");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "dynamicData");
        this.guestNameFormatter = guestNameFormatter;
        this.dynamicData = magicAccessDynamicData;
    }

    private final String getContentDescription(String fullName, int currentGuestIndex, int totalGuests, Integer usesRemaining, Integer usesAllowed) {
        String strReplace$default;
        String strReplace$default2;
        String itemPositionInList;
        String strReplace$default3;
        String itemPositionInList2;
        String strReplace$default4;
        MADetailCMSDocument mADetailCMSDocument = (MADetailCMSDocument) this.dynamicData.getDocument();
        MADetailCMSCommon common = mADetailCMSDocument != null ? mADetailCMSDocument.getCommon() : null;
        if (common == null || (itemPositionInList2 = common.getItemPositionInList()) == null || (strReplace$default4 = StringsKt.replace$default(itemPositionInList2, "{itemPosition}", String.valueOf(currentGuestIndex), false, 4, (Object) null)) == null || (strReplace$default = StringsKt.replace$default(strReplace$default4, "{itemCount}", String.valueOf(totalGuests), false, 4, (Object) null)) == null) {
            strReplace$default = currentGuestIndex + " of " + totalGuests;
        }
        String str = fullName + " Guest " + strReplace$default;
        if (usesRemaining == null || usesAllowed == null) {
            return str;
        }
        if (common == null || (itemPositionInList = common.getItemPositionInList()) == null || (strReplace$default3 = StringsKt.replace$default(itemPositionInList, "{itemPosition}", String.valueOf(usesRemaining.intValue()), false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default3, "{itemCount}", String.valueOf(usesAllowed.intValue()), false, 4, (Object) null)) == null) {
            strReplace$default2 = usesRemaining + " of " + usesAllowed;
        }
        return str + "," + strReplace$default2 + " experiences remaining";
    }

    private final String getExperiencesInfo(Integer usesRemaining, Integer usesAllowed) {
        if (usesRemaining == null || usesAllowed == null) {
            return null;
        }
        return usesRemaining + "/" + usesAllowed;
    }

    public static /* synthetic */ MAPassDetailsPartyMemberUIModel invoke$default(EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, EntitlementGuestDetails entitlementGuestDetails, int i, int i2, Integer num, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            num = null;
        }
        return entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper.invoke(entitlementGuestDetails, i, i2, num);
    }

    @NotNull
    public final MAPassDetailsPartyMemberUIModel invoke(@NotNull EntitlementGuestDetails guest, int currentGuestIndex, int totalGuests, @Nullable Integer usesAllowed) {
        Intrinsics.checkNotNullParameter(guest, "guest");
        String fullName = this.guestNameFormatter.formatFullName(guest.getFirstName(), guest.getLastName(), guest.getActive(), guest.isRegistered(), guest.getMepSerialNumber(), guest.getGuestId());
        String experiencesInfo = getExperiencesInfo(guest.getUsesRemaining(), usesAllowed);
        return new MAPassDetailsPartyMemberUIModel(guest.getAvatarImage(), fullName, getContentDescription(fullName, currentGuestIndex, totalGuests, guest.getUsesRemaining(), usesAllowed), experiencesInfo);
    }
}

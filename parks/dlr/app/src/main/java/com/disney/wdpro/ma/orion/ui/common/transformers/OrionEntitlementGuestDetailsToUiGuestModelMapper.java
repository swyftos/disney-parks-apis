package com.disney.wdpro.ma.orion.ui.common.transformers;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.common.OrionDestination;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/transformers/OrionEntitlementGuestDetailsToUiGuestModelMapper;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "orionDestination", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;Lcom/disney/wdpro/analytics/o;)V", "", OrionDeepLinkConstants.ID_KEY, "getIdLastFour", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "toOrionAdmissionType", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails$MAEntitlementGuestTicketType;)Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "input", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$NotEligible;", "notEligibleState", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModelUi;", "map", "(Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel$GuestEligibilityState$NotEligible;)Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "getOrionDestination", "()Lcom/disney/wdpro/ma/orion/domain/repositories/common/OrionDestination;", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEntitlementGuestDetailsToUiGuestModelMapper {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionDestination orionDestination;

    @Inject
    public OrionEntitlementGuestDetailsToUiGuestModelMapper(@NotNull OrionDestination orionDestination, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionDestination, "orionDestination");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.orionDestination = orionDestination;
        this.crashHelper = oVar;
    }

    private final String getIdLastFour(String id) {
        if (id.length() < 4) {
            return "";
        }
        String strSubstring = id.substring(id.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ OrionGuestModel map$default(OrionEntitlementGuestDetailsToUiGuestModelMapper orionEntitlementGuestDetailsToUiGuestModelMapper, MAEntitlementGuestDetails mAEntitlementGuestDetails, com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible notEligible, int i, Object obj) {
        if ((i & 2) != 0) {
            notEligible = null;
        }
        return orionEntitlementGuestDetailsToUiGuestModelMapper.map(mAEntitlementGuestDetails, notEligible);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionAdmissionType toOrionAdmissionType(MAEntitlementGuestDetails.MAEntitlementGuestTicketType mAEntitlementGuestTicketType) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Special.INSTANCE)) {
            return OrionAdmissionType.SPECIAL_EVENT;
        }
        if (Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Ticket.INSTANCE)) {
            return OrionAdmissionType.TICKET;
        }
        if (Intrinsics.areEqual(mAEntitlementGuestTicketType, MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass.INSTANCE)) {
            return OrionAdmissionType.PASS;
        }
        if (!(mAEntitlementGuestTicketType instanceof MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Unknown) && mAEntitlementGuestTicketType != null) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(new IllegalStateException("Unrecognized ticket type " + mAEntitlementGuestTicketType));
        return OrionAdmissionType.TICKET;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @NotNull
    public final OrionDestination getOrionDestination() {
        return this.orionDestination;
    }

    @NotNull
    public final OrionGuestModel map(@NotNull MAEntitlementGuestDetails input, @Nullable com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel.GuestEligibilityState.NotEligible notEligibleState) {
        String str;
        Intrinsics.checkNotNullParameter(input, "input");
        OrionGuestModel.PartyIneligibleReasonInfo partyIneligibleReasonInfo = notEligibleState != null ? new OrionGuestModel.PartyIneligibleReasonInfo(notEligibleState.getReason(), notEligibleState.getAdditionalReasonInfo()) : null;
        OrionDestination orionDestination = this.orionDestination;
        OrionDestination orionDestination2 = OrionDestination.DLR;
        MAImageCropStrategy mAImageCropStrategy = orionDestination == orionDestination2 ? MAImageCropStrategy.NONE : MAImageCropStrategy.CIRCULAR;
        if (orionDestination == orionDestination2) {
            str = OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + getIdLastFour(input.getGuestId());
        } else {
            str = "";
        }
        boolean zIsOwner = input.isOwner();
        String guestId = input.getGuestId();
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(input.getAvatarImage(), mAImageCropStrategy);
        String str2 = input.getFirstName() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + input.getLastName() + str;
        boolean zAreEqual = Intrinsics.areEqual(input.getGuestTicketType(), MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass.INSTANCE);
        MAEntitlementGuestDetails.MAEntitlementGuestTicketType guestTicketType = input.getGuestTicketType();
        return new OrionGuestModel(zIsOwner, guestId, mAImageAsset, str2, zAreEqual, null, guestTicketType != null ? toOrionAdmissionType(guestTicketType) : null, partyIneligibleReasonInfo);
    }
}

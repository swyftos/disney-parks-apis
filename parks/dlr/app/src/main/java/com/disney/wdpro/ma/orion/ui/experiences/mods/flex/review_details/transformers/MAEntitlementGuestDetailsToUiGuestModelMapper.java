package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.transformers;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.transformers.ToOrionAdmissionTypeKt;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsScreenConfig;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/transformers/MAEntitlementGuestDetailsToUiGuestModelMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementGuestDetails;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsScreenConfig;)V", "map", "input", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAEntitlementGuestDetailsToUiGuestModelMapper implements ModelMapper<MAEntitlementGuestDetails, OrionGuestModel> {
    public static final int $stable = 0;

    @NotNull
    private final OrionFlexModsReviewDetailsScreenConfig screenConfig;

    @Inject
    public MAEntitlementGuestDetailsToUiGuestModelMapper(@NotNull OrionFlexModsReviewDetailsScreenConfig orionFlexModsReviewDetailsScreenConfig) {
        Intrinsics.checkNotNullParameter(orionFlexModsReviewDetailsScreenConfig, "screenConfig");
        this.screenConfig = orionFlexModsReviewDetailsScreenConfig;
    }

    @NotNull
    public OrionGuestModel map(@NotNull MAEntitlementGuestDetails input) {
        Intrinsics.checkNotNullParameter(input, "input");
        MAImageCropStrategy mAImageCropStrategy = this.screenConfig.getUsesAdmissionTypeIcons() ? MAImageCropStrategy.NONE : MAImageCropStrategy.CIRCULAR;
        boolean zIsOwner = input.isOwner();
        String guestId = input.getGuestId();
        MAAssetType.MAImageAsset mAImageAsset = new MAAssetType.MAImageAsset(input.getAvatarImage(), mAImageCropStrategy);
        String firstName = input.getFirstName();
        if (firstName == null) {
            firstName = "";
        }
        String str = firstName;
        boolean zAreEqual = Intrinsics.areEqual(input.getGuestTicketType(), MAEntitlementGuestDetails.MAEntitlementGuestTicketType.Pass.INSTANCE);
        MAEntitlementGuestDetails.MAEntitlementGuestTicketType guestTicketType = input.getGuestTicketType();
        return new OrionGuestModel(zIsOwner, guestId, mAImageAsset, str, zAreEqual, null, guestTicketType != null ? ToOrionAdmissionTypeKt.toOrionAdmissionType(guestTicketType) : null, null);
    }
}

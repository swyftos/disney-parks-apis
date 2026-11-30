package com.disney.wdpro.ma.detail.ui.detail.nonstandard;

import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.DLRDestinationDetailsModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementDetails;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementParkModel;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementReasonModel;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0010J5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0012J5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0014J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\nH\u0002J\"\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailsVariantProvider;", "", "viewTypesFactory", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewTypeFactory;", "<init>", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardPassDetailsViewTypeFactory;)V", "getDisabilityAccessServiceViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "entitlement", "Lcom/disney/wdpro/ma/detail/domain/repositories/details/domain/EntitlementDetails;", "screenContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "redeemCtaListener", "Lkotlin/Function0;", "", "getDisabilityAccessServiceViewTypes$ma_detail_ui_release", "getFDSViewTypes", "getFDSViewTypes$ma_detail_ui_release", "getNonStandardInventoryViewTypes", "getNonStandardInventoryViewTypes$ma_detail_ui_release", "getViewTypesBasedOnDates", "getViewTypesBasedOnDates$ma_detail_ui_release", "getNonStandardVariantBasedOnDates", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants;", "dlrDestinationDetailsUiModel", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/DLRDestinationDetailsUIModel;", "getNonStandardType", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$NonStandardInventoryVariant$NonStandardType;", "getDlrDestinationDetailsUiModel", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MANonStandardDetailsVariantProvider {

    @NotNull
    private final MANonStandardPassDetailsViewTypeFactory viewTypesFactory;

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementReasonModel.values().length];
            try {
                iArr[EntitlementReasonModel.ACCESSIBILITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementReasonModel.ADVANCED_ACCESSIBILITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementReasonModel.LOCATION_RETURN_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntitlementReasonModel.RIDER_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntitlementReasonModel.RESORT_HOTEL_BENEFIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MANonStandardDetailsVariantProvider(@NotNull MANonStandardPassDetailsViewTypeFactory mANonStandardPassDetailsViewTypeFactory) {
        Intrinsics.checkNotNullParameter(mANonStandardPassDetailsViewTypeFactory, "viewTypesFactory");
        this.viewTypesFactory = mANonStandardPassDetailsViewTypeFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getDisabilityAccessServiceViewTypes$ma_detail_ui_release$default(MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, EntitlementDetails entitlementDetails, PassDetailsScreenContent passDetailsScreenContent, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return mANonStandardDetailsVariantProvider.getDisabilityAccessServiceViewTypes$ma_detail_ui_release(entitlementDetails, passDetailsScreenContent, function0);
    }

    private final DLRDestinationDetailsUIModel getDlrDestinationDetailsUiModel(EntitlementDetails entitlement, Function0<Unit> redeemCtaListener) {
        DLRDestinationDetailsModel dlrDestinationDetailsModel = entitlement.getDlrDestinationDetailsModel();
        if (dlrDestinationDetailsModel == null || !dlrDestinationDetailsModel.isRedeemable()) {
            return null;
        }
        return new DLRDestinationDetailsUIModel(true, redeemCtaListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getFDSViewTypes$ma_detail_ui_release$default(MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, EntitlementDetails entitlementDetails, PassDetailsScreenContent passDetailsScreenContent, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return mANonStandardDetailsVariantProvider.getFDSViewTypes$ma_detail_ui_release(entitlementDetails, passDetailsScreenContent, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getNonStandardInventoryViewTypes$ma_detail_ui_release$default(MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, EntitlementDetails entitlementDetails, PassDetailsScreenContent passDetailsScreenContent, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return mANonStandardDetailsVariantProvider.getNonStandardInventoryViewTypes$ma_detail_ui_release(entitlementDetails, passDetailsScreenContent, function0);
    }

    private final MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType getNonStandardType(EntitlementDetails entitlement) {
        EntitlementReasonModel reason = entitlement.getReason();
        int i = reason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i == 1) {
            return MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.ACCESSIBILITY;
        }
        if (i == 2) {
            return MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.ADVANCED_ACCESSIBILITY;
        }
        if (i == 3) {
            return MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.LOCATION_RETURN_TIME;
        }
        if (i != 4) {
            return i != 5 ? MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.OTHER : MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.RESORT_HOTEL_BENEFIT;
        }
        return MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType.RIDER_SWITCH;
    }

    private final MANonStandardDetailVariants getNonStandardVariantBasedOnDates(EntitlementDetails entitlement, DLRDestinationDetailsUIModel dlrDestinationDetailsUiModel) {
        MANonStandardDetailVariants.NonStandardInventoryVariant.NonStandardType nonStandardType = getNonStandardType(entitlement);
        List<EntitlementParkModel> includedParks = entitlement.getIncludedParks();
        boolean z = (includedParks != null ? includedParks.size() : 0) > 1;
        if (Intrinsics.areEqual(entitlement.getTemporalState(), MAEntitlementTemporalState.UnknownTemporal.INSTANCE)) {
            return new MANonStandardDetailVariants.DefaultVariant(nonStandardType, entitlement.getExperienceFacility(), entitlement.getParkFacility(), entitlement.getFacetsMap(), entitlement.getShowStartTime(), entitlement.getShowEndTime(), entitlement.getGuests(), entitlement.getHasMultipleExperiences(), z, entitlement.getOriginalExperienceName(), entitlement.getUsesAllowed(), entitlement.getFacilitySchedule(), dlrDestinationDetailsUiModel);
        }
        return new MANonStandardDetailVariants.NonStandardInventoryVariant(nonStandardType, entitlement.getExperienceFacility(), entitlement.getParkFacility(), entitlement.getFacetsMap(), entitlement.getTemporalState(), entitlement.getShowtime(), entitlement.getShowStartTime(), entitlement.getShowEndTime(), entitlement.getGuests(), entitlement.getHasMultipleExperiences(), z, entitlement.getOriginalExperienceName(), entitlement.getUsesAllowed(), entitlement.getFacilitySchedule(), dlrDestinationDetailsUiModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getViewTypesBasedOnDates$ma_detail_ui_release$default(MANonStandardDetailsVariantProvider mANonStandardDetailsVariantProvider, EntitlementDetails entitlementDetails, PassDetailsScreenContent passDetailsScreenContent, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        return mANonStandardDetailsVariantProvider.getViewTypesBasedOnDates$ma_detail_ui_release(entitlementDetails, passDetailsScreenContent, function0);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getDisabilityAccessServiceViewTypes$ma_detail_ui_release(@NotNull EntitlementDetails entitlement, @NotNull PassDetailsScreenContent screenContent, @Nullable Function0<Unit> redeemCtaListener) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        return this.viewTypesFactory.getViewTypes(new MANonStandardDetailVariants.DisabilityAccessService(entitlement.getExperienceFacility(), entitlement.getParkFacility(), entitlement.getFacetsMap(), entitlement.getTemporalState(), entitlement.getShowtime(), entitlement.getShowStartTime(), entitlement.getShowEndTime(), entitlement.getGuests(), entitlement.getHasMultipleExperiences(), entitlement.getHasMultipleParks(), entitlement.getUsesAllowed(), entitlement.getFacilitySchedule(), entitlement.getFacilityScheduleByScheduleType(), getDlrDestinationDetailsUiModel(entitlement, redeemCtaListener), entitlement.getExperienceEndsBeforeParkClose(), entitlement.getShowStartDateTime(), entitlement.getShowEndDateTime()), screenContent);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getFDSViewTypes$ma_detail_ui_release(@NotNull EntitlementDetails entitlement, @NotNull PassDetailsScreenContent screenContent, @Nullable Function0<Unit> redeemCtaListener) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        return this.viewTypesFactory.getViewTypes(new MANonStandardDetailVariants.FDSVariant(entitlement.getExperienceFacility(), entitlement.getParkFacility(), entitlement.getFacetsMap(), entitlement.getTemporalState(), entitlement.getShowtime(), entitlement.getShowStartTime(), entitlement.getShowEndTime(), entitlement.getGuests(), entitlement.getHasMultipleExperiences(), entitlement.getHasMultipleParks(), entitlement.getUsesAllowed(), entitlement.getFacilitySchedule(), getDlrDestinationDetailsUiModel(entitlement, redeemCtaListener)), screenContent);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getNonStandardInventoryViewTypes$ma_detail_ui_release(@NotNull EntitlementDetails entitlement, @NotNull PassDetailsScreenContent screenContent, @Nullable Function0<Unit> redeemCtaListener) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        return this.viewTypesFactory.getViewTypes(new MANonStandardDetailVariants.NonStandardInventoryVariant(getNonStandardType(entitlement), entitlement.getExperienceFacility(), entitlement.getParkFacility(), entitlement.getFacetsMap(), entitlement.getTemporalState(), entitlement.getShowtime(), entitlement.getShowStartTime(), entitlement.getShowEndTime(), entitlement.getGuests(), entitlement.getHasMultipleExperiences(), entitlement.getHasMultipleParks(), entitlement.getOriginalExperienceName(), entitlement.getUsesAllowed(), entitlement.getFacilitySchedule(), getDlrDestinationDetailsUiModel(entitlement, redeemCtaListener)), screenContent);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypesBasedOnDates$ma_detail_ui_release(@NotNull EntitlementDetails entitlement, @NotNull PassDetailsScreenContent screenContent, @Nullable Function0<Unit> redeemCtaListener) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        return this.viewTypesFactory.getViewTypes(getNonStandardVariantBasedOnDates(entitlement, getDlrDestinationDetailsUiModel(entitlement, redeemCtaListener)), screenContent);
    }
}

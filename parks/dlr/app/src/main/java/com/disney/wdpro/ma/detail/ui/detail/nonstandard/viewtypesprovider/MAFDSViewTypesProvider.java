package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import com.disney.wdpro.ma.detail.domain.repositories.content.DASTypeContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsCommonContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsAttractionInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsSubtitleWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardDetailVariants;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsAccessibilitySectionViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsMapDirectionsCtaViewTypeProvider;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MAFDSViewTypesProvider;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MABaseNonStandardPassDetailsViewTypesProvider;", "context", "Landroid/content/Context;", "guestsMapper", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;", "accessibilityViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider;", "timeViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;", "mapDirectionsCtaViewTypeProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsMapDirectionsCtaViewTypeProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsMapDirectionsCtaViewTypeProvider;)V", "getViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "nonStandardPassVariant", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$FDSVariant;", "screenContent", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "getTimeDetailsViewType", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "title", "", "description", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMAFDSViewTypesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAFDSViewTypesProvider.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MAFDSViewTypesProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
public final class MAFDSViewTypesProvider extends MABaseNonStandardPassDetailsViewTypesProvider {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MAFDSViewTypesProvider(@NotNull Context context, @NotNull EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, @NotNull MADetailsAccessibilitySectionViewTypesProvider mADetailsAccessibilitySectionViewTypesProvider, @NotNull MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider, @NotNull MADetailsMapDirectionsCtaViewTypeProvider mADetailsMapDirectionsCtaViewTypeProvider) {
        super(context, entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, mADetailsAccessibilitySectionViewTypesProvider, mADetailsTimeViewTypesProvider, mADetailsMapDirectionsCtaViewTypeProvider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, "guestsMapper");
        Intrinsics.checkNotNullParameter(mADetailsAccessibilitySectionViewTypesProvider, "accessibilityViewTypesProvider");
        Intrinsics.checkNotNullParameter(mADetailsTimeViewTypesProvider, "timeViewTypesProvider");
        Intrinsics.checkNotNullParameter(mADetailsMapDirectionsCtaViewTypeProvider, "mapDirectionsCtaViewTypeProvider");
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getTimeDetailsViewType(String title, String description) {
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(getContext(), R.style.TWDCFont_Light_C2_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(description, new TextAppearanceSpan(getContext(), R.style.TWDCFont_Heavy_B1_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 8388611, spannableStringBuilderAppend2, null, null, 24, null);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull MANonStandardDetailVariants.FDSVariant nonStandardPassVariant, @NotNull PassDetailsScreenContent screenContent) {
        Facility experienceFacility;
        Intrinsics.checkNotNullParameter(nonStandardPassVariant, "nonStandardPassVariant");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        PassDetailsCommonContent common = screenContent.getCommon();
        DASTypeContent das = screenContent.getDas();
        ArrayList arrayList = new ArrayList();
        MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType attractionInfoViewType = getAttractionInfoViewType(nonStandardPassVariant.getHasMultipleExperiences(), nonStandardPassVariant.getHasMultipleParks(), nonStandardPassVariant.getExperienceFacility(), nonStandardPassVariant.getParkFacility(), screenContent.getCommon(), screenContent.getFds().getTypeDescription().getText());
        if (attractionInfoViewType != null) {
            arrayList.add(attractionInfoViewType);
        }
        MAEntitlementTemporalState temporalState = nonStandardPassVariant.getTemporalState();
        if (temporalState instanceof MAEntitlementTemporalState.AllDay) {
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType = getDateDetailsViewType(common.getValidOn().getText(), ((MAEntitlementTemporalState.AllDay) nonStandardPassVariant.getTemporalState()).getDate());
            if (dateDetailsViewType != null) {
                arrayList.add(dateDetailsViewType);
            }
        } else if (temporalState instanceof MAEntitlementTemporalState.MultipleDates) {
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType2 = getDateDetailsViewType(common.getValidStarting().getText(), ((MAEntitlementTemporalState.MultipleDates) nonStandardPassVariant.getTemporalState()).getStartDate());
            if (dateDetailsViewType2 != null) {
                arrayList.add(dateDetailsViewType2);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType3 = getDateDetailsViewType(common.getValidThrough().getText(), ((MAEntitlementTemporalState.MultipleDates) nonStandardPassVariant.getTemporalState()).getEndDate());
            if (dateDetailsViewType3 != null) {
                arrayList.add(dateDetailsViewType3);
            }
        } else if (temporalState instanceof MAEntitlementTemporalState.MultipleDatesWithTimes) {
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType startEndTimeDetailsViewType = getStartEndTimeDetailsViewType(common.getArriveBetween().getText(), ((MAEntitlementTemporalState.MultipleDatesWithTimes) nonStandardPassVariant.getTemporalState()).getStartDateTime(), ((MAEntitlementTemporalState.MultipleDatesWithTimes) nonStandardPassVariant.getTemporalState()).getEndDateTime());
            if (startEndTimeDetailsViewType != null) {
                arrayList.add(startEndTimeDetailsViewType);
            }
        } else if (temporalState instanceof MAEntitlementTemporalState.SingleDayStartTime) {
            arrayList.add(getDateWithTimeViewType(common.getValidStarting().getText(), ((MAEntitlementTemporalState.SingleDayStartTime) nonStandardPassVariant.getTemporalState()).getStartDateTime()));
        } else if (temporalState instanceof MAEntitlementTemporalState.SingleDayTimeRange) {
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType startEndTimeDetailsViewType2 = getStartEndTimeDetailsViewType(common.getArrivalWindow().getText(), ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getStartDateTime(), ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getEndDateTime());
            if (startEndTimeDetailsViewType2 != null) {
                arrayList.add(startEndTimeDetailsViewType2);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType timeDetailsViewType = getTimeDetailsViewType(common.getShowTime().getText(), ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getStartDateTime());
            if (timeDetailsViewType != null) {
                arrayList.add(timeDetailsViewType);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType4 = getDateDetailsViewType(das.getValidOn().getText(), ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getStartDateTime().toLocalDate());
            if (dateDetailsViewType4 != null) {
                arrayList.add(dateDetailsViewType4);
            }
        }
        MAHyperionButtonDelegateAdapter.Model redeemCtaViewType = getRedeemCtaViewType(common.getRedeemCta(), nonStandardPassVariant.getDlrDestinationDetailsModel());
        if (redeemCtaViewType != null) {
            arrayList.add(redeemCtaViewType);
        }
        if (nonStandardPassVariant.getHasMultipleExperiences()) {
            arrayList.add(getWhatsThisViewType(false, nonStandardPassVariant.getHasMultipleExperiences(), null, screenContent.getWhatsThisSection(), true));
        } else {
            arrayList.add(getMapDirectionsCtaViewType(common));
        }
        arrayList.add(getPartyListViewType(nonStandardPassVariant.getGuests(), das.getPartyHeader().getText()));
        if (!nonStandardPassVariant.getHasMultipleExperiences() && (experienceFacility = nonStandardPassVariant.getExperienceFacility()) != null) {
            arrayList.addAll(MABaseNonStandardPassDetailsViewTypesProvider.getFacilityInformationViewTypes$default(this, experienceFacility, nonStandardPassVariant.getFacilityFacets(), common, nonStandardPassVariant.getFacilitySchedule(), null, 16, null));
        }
        return ListExtensionsKt.intersperse(arrayList, getHorizontalLineViewType());
    }
}

package com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.detail.domain.common.MAEntitlementTemporalState;
import com.disney.wdpro.ma.detail.domain.repositories.content.DASTypeContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsCommonContent;
import com.disney.wdpro.ma.detail.domain.repositories.content.PassDetailsScreenContent;
import com.disney.wdpro.ma.detail.domain.repositories.details.domain.EntitlementGuestDetails;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsAttractionInfoDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsSubtitleWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsTwoCtasWithDescriptionDelegateAdapter;
import com.disney.wdpro.ma.detail.ui.detail.mappers.EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.MANonStandardDetailVariants;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsAccessibilitySectionViewTypesProvider;
import com.disney.wdpro.ma.detail.ui.detail.nonstandard.viewtypesprovider.helper.MADetailsMapDirectionsCtaViewTypeProvider;
import com.disney.wdpro.ma.detail.ui.detail.viewtypesprovider.MADetailsTimeViewTypesProvider;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ListExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.service.business.DestinationCode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MADisabilityAccessServiceViewTypesProvider;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MABaseNonStandardPassDetailsViewTypesProvider;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;", "guestsMapper", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider;", "accessibilityViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;", "timeViewTypesProvider", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsMapDirectionsCtaViewTypeProvider;", "mapDirectionsCtaViewTypeProvider", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/n;Landroid/content/Context;Lcom/disney/wdpro/ma/detail/ui/detail/mappers/EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsAccessibilitySectionViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/viewtypesprovider/MADetailsTimeViewTypesProvider;Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/helper/MADetailsMapDirectionsCtaViewTypeProvider;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;", "content", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewType;", "getMapWithCancelCtasViewType", "(Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsCommonContent;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsTwoCtasWithDescriptionDelegateAdapter$PassDetailsTwoCtasWithDescriptionViewType;", "", "title", "description", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "getTimeDetailsViewType", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "Ljava/util/Date;", "showtime", "getShowTimeDetailsLabel", "(Ljava/lang/String;Ljava/util/Date;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsSubtitleWithDescriptionDelegateAdapter$PassDetailsSubtitleWithDescriptionViewType;", "Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DisabilityAccessService;", "nonStandardPassVariant", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;", "screenContent", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getViewTypes", "(Lcom/disney/wdpro/ma/detail/ui/detail/nonstandard/MANonStandardDetailVariants$DisabilityAccessService;Lcom/disney/wdpro/ma/detail/domain/repositories/content/PassDetailsScreenContent;)Ljava/util/List;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/x;", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
@SourceDebugExtension({"SMAP\nMADisabilityAccessServiceViewTypesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MADisabilityAccessServiceViewTypesProvider.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MADisabilityAccessServiceViewTypesProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,288:1\n1#2:289\n1807#3,3:290\n*S KotlinDebug\n*F\n+ 1 MADisabilityAccessServiceViewTypesProvider.kt\ncom/disney/wdpro/ma/detail/ui/detail/nonstandard/viewtypesprovider/MADisabilityAccessServiceViewTypesProvider\n*L\n225#1:290,3\n*E\n"})
public final class MADisabilityAccessServiceViewTypesProvider extends MABaseNonStandardPassDetailsViewTypesProvider {

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public MADisabilityAccessServiceViewTypesProvider(@NotNull n nVar, @NotNull Context context, @NotNull EntitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, @NotNull MADetailsAccessibilitySectionViewTypesProvider mADetailsAccessibilitySectionViewTypesProvider, @NotNull MADetailsTimeViewTypesProvider mADetailsTimeViewTypesProvider, @NotNull MADetailsMapDirectionsCtaViewTypeProvider mADetailsMapDirectionsCtaViewTypeProvider, @NotNull x xVar) {
        super(context, entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, mADetailsAccessibilitySectionViewTypesProvider, mADetailsTimeViewTypesProvider, mADetailsMapDirectionsCtaViewTypeProvider);
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entitlementGuestDetailsToPassDetailsPartyMemberUIModelMapper, "guestsMapper");
        Intrinsics.checkNotNullParameter(mADetailsAccessibilitySectionViewTypesProvider, "accessibilityViewTypesProvider");
        Intrinsics.checkNotNullParameter(mADetailsTimeViewTypesProvider, "timeViewTypesProvider");
        Intrinsics.checkNotNullParameter(mADetailsMapDirectionsCtaViewTypeProvider, "mapDirectionsCtaViewTypeProvider");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.parkAppConfiguration = nVar;
        this.time = xVar;
    }

    private final MADetailsTwoCtasWithDescriptionDelegateAdapter.PassDetailsTwoCtasWithDescriptionViewType getMapWithCancelCtasViewType(PassDetailsCommonContent content) {
        int i;
        TextWithAccessibility findOnMap;
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), DestinationCode.WDW.getDestinationCode())) {
            i = R.string.icon_walking;
            findOnMap = content.getGetDirections();
        } else {
            i = R.string.icon_maps;
            findOnMap = content.getFindOnMap();
        }
        return new MADetailsTwoCtasWithDescriptionDelegateAdapter.PassDetailsTwoCtasWithDescriptionViewType(i, findOnMap, R.string.icon_close_button, content.getCancel());
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getShowTimeDetailsLabel(String title, Date showtime) {
        if (showtime == null) {
            return null;
        }
        String str = LocalDateTime.ofInstant(showtime.toInstant(), this.time.F().toZoneId()).format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return getTimeDetailsViewType(title, str);
    }

    private final MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType getTimeDetailsViewType(String title, String description) {
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append(title, new TextAppearanceSpan(getContext(), R.style.TWDCFont_Light_C2_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend, "append(...)");
        SpannableStringBuilder spannableStringBuilderAppend2 = new SpannableStringBuilder().append(description, new TextAppearanceSpan(getContext(), R.style.TWDCFont_Heavy_B1_D), 0);
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderAppend2, "append(...)");
        return new MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType(spannableStringBuilderAppend, 8388611, spannableStringBuilderAppend2, null, null, 24, null);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull MANonStandardDetailVariants.DisabilityAccessService nonStandardPassVariant, @NotNull PassDetailsScreenContent screenContent) {
        Facility experienceFacility;
        Intrinsics.checkNotNullParameter(nonStandardPassVariant, "nonStandardPassVariant");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        PassDetailsCommonContent common = screenContent.getCommon();
        DASTypeContent das = screenContent.getDas();
        ArrayList arrayList = new ArrayList();
        MADetailsAttractionInfoDelegateAdapter.PassDetailsAttractionInfoViewType attractionInfoViewType = getAttractionInfoViewType(nonStandardPassVariant.getHasMultipleExperiences(), nonStandardPassVariant.getHasMultipleParks(), nonStandardPassVariant.getExperienceFacility(), nonStandardPassVariant.getParkFacility(), screenContent.getCommon(), screenContent.getDas().getTypeDescription().getText());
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
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType startEndTimeDetailsViewType = getStartEndTimeDetailsViewType(common.getOfferTimeShowTimeLabel().getText(), ((MAEntitlementTemporalState.MultipleDatesWithTimes) nonStandardPassVariant.getTemporalState()).getStartDateTime(), ((MAEntitlementTemporalState.MultipleDatesWithTimes) nonStandardPassVariant.getTemporalState()).getEndDateTime());
            if (startEndTimeDetailsViewType != null) {
                arrayList.add(startEndTimeDetailsViewType);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType showTimeDetailsLabel = getShowTimeDetailsLabel(common.getShowTimeLabel().getText(), nonStandardPassVariant.getShowStartDateTime());
            if (showTimeDetailsLabel != null) {
                arrayList.add(showTimeDetailsLabel);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType4 = getDateDetailsViewType(das.getValidOn().getText(), ((MAEntitlementTemporalState.MultipleDatesWithTimes) nonStandardPassVariant.getTemporalState()).getStartDateTime().toLocalDate());
            if (dateDetailsViewType4 != null) {
                arrayList.add(dateDetailsViewType4);
            }
        } else if (temporalState instanceof MAEntitlementTemporalState.SingleDayStartTime) {
            String text = common.getOfferTimeLabel().getText();
            String str = ((MAEntitlementTemporalState.SingleDayStartTime) nonStandardPassVariant.getTemporalState()).getStartDateTime().format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            arrayList.add(getTimeDetailsViewType(text, str));
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType showTimeDetailsLabel2 = getShowTimeDetailsLabel(common.getShowTimeLabel().getText(), nonStandardPassVariant.getShowStartDateTime());
            if (showTimeDetailsLabel2 != null) {
                arrayList.add(showTimeDetailsLabel2);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType5 = getDateDetailsViewType(das.getValidOn().getText(), ((MAEntitlementTemporalState.SingleDayStartTime) nonStandardPassVariant.getTemporalState()).getStartDateTime().toLocalDate());
            if (dateDetailsViewType5 != null) {
                arrayList.add(dateDetailsViewType5);
            }
        } else if (temporalState instanceof MAEntitlementTemporalState.SingleDayStartTimeWithSameDayEndDate) {
            String text2 = common.getOfferTimeLabel().getText();
            String str2 = ((MAEntitlementTemporalState.SingleDayStartTimeWithSameDayEndDate) nonStandardPassVariant.getTemporalState()).getStartDateTime().format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            arrayList.add(getTimeDetailsViewType(text2, str2));
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType showTimeDetailsLabel3 = getShowTimeDetailsLabel(common.getShowTimeLabel().getText(), nonStandardPassVariant.getShowStartDateTime());
            if (showTimeDetailsLabel3 != null) {
                arrayList.add(showTimeDetailsLabel3);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType6 = getDateDetailsViewType(das.getValidOn().getText(), ((MAEntitlementTemporalState.SingleDayStartTimeWithSameDayEndDate) nonStandardPassVariant.getTemporalState()).getEndDate());
            if (dateDetailsViewType6 != null) {
                arrayList.add(dateDetailsViewType6);
            }
        } else if (temporalState instanceof MAEntitlementTemporalState.SingleDayTimeRange) {
            if (Intrinsics.areEqual(nonStandardPassVariant.getExperienceEndsBeforeParkClose(), Boolean.TRUE)) {
                MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType startEndTimeDetailsViewType2 = getStartEndTimeDetailsViewType(common.getOfferTimeShowTimeLabel().getText(), ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getStartDateTime(), ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getEndDateTime());
                if (startEndTimeDetailsViewType2 != null) {
                    arrayList.add(startEndTimeDetailsViewType2);
                }
            } else {
                String text3 = common.getOfferTimeLabel().getText();
                String str3 = ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getStartDateTime().format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                arrayList.add(getTimeDetailsViewType(text3, str3));
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType showTimeDetailsLabel4 = getShowTimeDetailsLabel(common.getShowTimeLabel().getText(), nonStandardPassVariant.getShowStartDateTime());
            if (showTimeDetailsLabel4 != null) {
                arrayList.add(showTimeDetailsLabel4);
            }
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType7 = getDateDetailsViewType(das.getValidOn().getText(), ((MAEntitlementTemporalState.SingleDayTimeRange) nonStandardPassVariant.getTemporalState()).getStartDateTime().toLocalDate());
            if (dateDetailsViewType7 != null) {
                arrayList.add(dateDetailsViewType7);
            }
        } else if (temporalState instanceof MAEntitlementTemporalState.RangedStartTimeWithEndDate) {
            String text4 = common.getOfferTimeLabel().getText();
            String str4 = ((MAEntitlementTemporalState.RangedStartTimeWithEndDate) nonStandardPassVariant.getTemporalState()).getStartDateTime().format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            arrayList.add(getTimeDetailsViewType(text4, str4));
            MADetailsSubtitleWithDescriptionDelegateAdapter.PassDetailsSubtitleWithDescriptionViewType dateDetailsViewType8 = getDateDetailsViewType(das.getValidOn().getText(), ((MAEntitlementTemporalState.RangedStartTimeWithEndDate) nonStandardPassVariant.getTemporalState()).getStartDateTime().toLocalDate());
            if (dateDetailsViewType8 != null) {
                arrayList.add(dateDetailsViewType8);
            }
        }
        MAHyperionButtonDelegateAdapter.Model redeemCtaViewType = getRedeemCtaViewType(common.getRedeemCta(), nonStandardPassVariant.getDlrDestinationDetailsModel());
        if (redeemCtaViewType != null) {
            arrayList.add(redeemCtaViewType);
        }
        if (!nonStandardPassVariant.getHasMultipleExperiences()) {
            List<EntitlementGuestDetails> guests = nonStandardPassVariant.getGuests();
            if (!(guests instanceof Collection) || !guests.isEmpty()) {
                Iterator<T> it = guests.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(getMapDirectionsCtaViewType(common));
                        break;
                    }
                    if (((EntitlementGuestDetails) it.next()).getCanCancel()) {
                        arrayList.add(getMapWithCancelCtasViewType(common));
                        break;
                    }
                }
            } else {
                arrayList.add(getMapDirectionsCtaViewType(common));
                break;
            }
        } else {
            arrayList.add(getWhatsThisViewType(false, nonStandardPassVariant.getHasMultipleExperiences(), null, screenContent.getWhatsThisSection(), true));
        }
        arrayList.add(getPartyListViewType(nonStandardPassVariant.getGuests(), das.getPartyHeader().getText()));
        if (!nonStandardPassVariant.getHasMultipleExperiences() && (experienceFacility = nonStandardPassVariant.getExperienceFacility()) != null) {
            arrayList.addAll(getFacilityInformationViewTypes(experienceFacility, nonStandardPassVariant.getFacilityFacets(), common, nonStandardPassVariant.getFacilitySchedule(), nonStandardPassVariant.getFacilityScheduleByScheduleType()));
        }
        return ListExtensionsKt.intersperse(arrayList, getHorizontalLineViewType());
    }
}

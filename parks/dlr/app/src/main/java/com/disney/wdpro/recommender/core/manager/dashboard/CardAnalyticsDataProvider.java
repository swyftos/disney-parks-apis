package com.disney.wdpro.recommender.core.manager.dashboard;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.OnboardedParty;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/CardAnalyticsDataProvider;", "", "card", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;", "dashboardAnalyticsDataProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardAnalyticsDataProvider;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "hasOnboarded", "", "<init>", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardAnalyticsDataProvider;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Z)V", "getStatus", "", "getContentId", "getModuleContext", "getPark", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardAnalyticsDataProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardAnalyticsDataProvider.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/CardAnalyticsDataProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,116:1\n1#2:117\n*E\n"})
public final class CardAnalyticsDataProvider {

    @NotNull
    public static final String DASHBOARD_MODULE_PREFERENCES_CONTENT_ID = "com.disney.dashboard.module.preferences";

    @NotNull
    public static final String ENTITY_TYPE_SUFFIX = ";entityType";

    @NotNull
    public static final String MULTIPLE = "Multiple";

    @NotNull
    private final RecommenderGenieCardDataModelImpl card;

    @NotNull
    private final DashboardAnalyticsDataProvider dashboardAnalyticsDataProvider;
    private final boolean hasOnboarded;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final OldOnboardingViewModel viewModel;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VQTypeEnum.values().length];
            try {
                iArr[VQTypeEnum.OpenSingle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VQTypeEnum.OpenMultiple.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VQTypeEnum.Summoned.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VQTypeEnum.UpcomingMultiple.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VQTypeEnum.UpcomingSingle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VQTypeEnum.Released.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VQTypeEnum.Expired.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CardAnalyticsDataProvider(@NotNull RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl, @NotNull DashboardAnalyticsDataProvider dashboardAnalyticsDataProvider, @NotNull RecommenderThemer recommenderThemer, @NotNull OldOnboardingViewModel oldOnboardingViewModel, boolean z) {
        Intrinsics.checkNotNullParameter(recommenderGenieCardDataModelImpl, "card");
        Intrinsics.checkNotNullParameter(dashboardAnalyticsDataProvider, "dashboardAnalyticsDataProvider");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        this.card = recommenderGenieCardDataModelImpl;
        this.dashboardAnalyticsDataProvider = dashboardAnalyticsDataProvider;
        this.recommenderThemer = recommenderThemer;
        this.viewModel = oldOnboardingViewModel;
        this.hasOnboarded = z;
    }

    @Nullable
    public final String getContentId() {
        UIRecommenderItem uiRecommenderItem = this.card.get_uiRecommenderItem();
        if (uiRecommenderItem == null) {
            return null;
        }
        if (!StringsKt.equals(uiRecommenderItem.getItemType(), "VQ", true)) {
            if (Intrinsics.areEqual(uiRecommenderItem.getItemType(), "RA")) {
                return DASHBOARD_MODULE_PREFERENCES_CONTENT_ID;
            }
            return null;
        }
        ItineraryItem itineraryItem = this.card.getItineraryItem();
        VQTypeEnum vQTypeEnumDetermineVQTypeEnum = itineraryItem != null ? RecommenderItineraryUtils.INSTANCE.determineVQTypeEnum(itineraryItem) : null;
        switch (vQTypeEnumDetermineVQTypeEnum == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vQTypeEnumDetermineVQTypeEnum.ordinal()]) {
            case 1:
            case 2:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdOpen);
            case 3:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdSummoned);
            case 4:
            case 5:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdUpcoming);
            case 6:
            case 7:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdExpired);
            default:
                return null;
        }
    }

    @Nullable
    public final String getModuleContext() {
        UIRecommenderItem uiRecommenderItem = this.card.get_uiRecommenderItem();
        if (!StringsKt.equals(uiRecommenderItem != null ? uiRecommenderItem.getItemType() : null, "VQ", true)) {
            return null;
        }
        ItineraryItem itineraryItem = this.card.getItineraryItem();
        VQTypeEnum vQTypeEnumDetermineVQTypeEnum = itineraryItem != null ? RecommenderItineraryUtils.INSTANCE.determineVQTypeEnum(itineraryItem) : null;
        switch (vQTypeEnumDetermineVQTypeEnum == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vQTypeEnumDetermineVQTypeEnum.ordinal()]) {
            case 1:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsOpenSingle);
            case 2:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsOpenMultiple);
            case 3:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsSummoned);
            case 4:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsUpcomingMultiple);
            case 5:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsUpcomingSingle);
            case 6:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsReleased);
            case 7:
                return this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsExpired);
            default:
                return null;
        }
    }

    @Nullable
    public final String getPark() {
        Facility facility;
        String parkId;
        String strSubstringBefore$default;
        Facility facility2;
        ItineraryParkHeaderData itineraryParkHeader;
        Facility facility3;
        String ancestorThemeParkId;
        ItineraryItem itineraryItem = this.card.getItineraryItem();
        if (itineraryItem != null ? Intrinsics.areEqual(itineraryItem.getMultipleParks(), Boolean.TRUE) : false) {
            return MULTIPLE;
        }
        UIRecommenderItem uiRecommenderItem = this.card.get_uiRecommenderItem();
        String strSubstringBefore$default2 = (uiRecommenderItem == null || (facility3 = uiRecommenderItem.getFacility()) == null || (ancestorThemeParkId = facility3.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
        String parkName = (strSubstringBefore$default2 == null || (itineraryParkHeader = this.recommenderThemer.getItineraryParkHeader(strSubstringBefore$default2)) == null) ? null : itineraryParkHeader.getParkName();
        if (parkName == null || StringsKt.isBlank(parkName)) {
            UIRecommenderItem uiRecommenderItem2 = this.card.get_uiRecommenderItem();
            parkName = (uiRecommenderItem2 == null || (facility2 = uiRecommenderItem2.getFacility()) == null) ? null : facility2.getAncestorThemePark();
        }
        if (parkName == null || StringsKt.isBlank(parkName)) {
            OnboardedParty onboardedParty = (OnboardedParty) this.viewModel.earliestBookingParty$recommender_lib_release().getValue();
            if (onboardedParty == null || (parkId = onboardedParty.getParkId()) == null) {
                parkId = (String) this.viewModel.selectedParkId$recommender_lib_release().getValue();
            }
            if (parkId != null && (strSubstringBefore$default = StringsKt.substringBefore$default(parkId, ";entityType", (String) null, 2, (Object) null)) != null) {
                ItineraryParkHeaderData itineraryParkHeader2 = this.recommenderThemer.getItineraryParkHeader(strSubstringBefore$default);
                parkName = itineraryParkHeader2 != null ? itineraryParkHeader2.getParkName() : null;
            }
        }
        if (!(parkName == null || StringsKt.isBlank(parkName))) {
            return parkName;
        }
        UIRecommenderItem uiRecommenderItem3 = this.card.get_uiRecommenderItem();
        if (uiRecommenderItem3 == null || (facility = uiRecommenderItem3.getFacility()) == null) {
            return null;
        }
        return facility.getAncestorResort();
    }

    @NotNull
    public final String getStatus() {
        String str = this.hasOnboarded ? "Onboarded" : "NotOnboarded";
        String vQStatus = this.dashboardAnalyticsDataProvider.getVQStatus();
        String string = this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansGEXPStatusFormat, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.ONBOARDING_STATUS, str)));
        if (vQStatus == null) {
            return string;
        }
        return ((Object) string) + vQStatus;
    }
}

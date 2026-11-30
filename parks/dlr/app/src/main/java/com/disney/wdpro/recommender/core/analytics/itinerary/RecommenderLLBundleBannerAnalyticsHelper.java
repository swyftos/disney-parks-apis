package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.extensions.DateExtensionsKt;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\"2\b\u0010\u000b\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b&\u0010'J#\u0010+\u001a\u00020*2\b\u0010\u000b\u001a\u0004\u0018\u00010!2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderLLBundleBannerAnalyticsHelper;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderCardAnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;", "trackingContent", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "clickTypeInfo", "", "", "buildBannerPressedContextMap", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)Ljava/util/Map;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;", "state", "getAnalyticsSection", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;)Ljava/lang/String;", "", "isDayOf", "getAnalyticsType", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerStates;Ljava/lang/Boolean;)Ljava/lang/String;", "productContentId", "selectedPark", "getAnalyticParkName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "trackBannerClick", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$BundleBannerTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getEventString", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "analyticsEvents", "getProductString", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;)Ljava/lang/String;", "", RecommenderThemerConstants.ORDER, "Lcom/disney/wdpro/recommender/core/model/SList1;", "getAnalyticsSList", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/core/model/SList1;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/commons/x;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderLLBundleBannerAnalyticsHelper implements RecommenderCardAnalyticsUtils {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderLLBundleContent.BundleBannerStates.values().length];
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.LEARN_MORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.FINISH_BOOKING_LL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.PURCHASE_LL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.BOOK_LL_NOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.BOOK_LL_AFTER_REDEEMING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecommenderLLBundleContent.BundleBannerStates.SELECTIONS_SECURED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RecommenderLLBundleBannerAnalyticsHelper(@NotNull k kVar, @NotNull RecommenderThemer recommenderThemer, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.recommenderThemer = recommenderThemer;
        this.time = xVar;
    }

    private final Map<String, String> buildBannerPressedContextMap(RecommenderTrackingContent.BundleBannerTrackingContent trackingContent, RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        SList1 analyticsSList$default = RecommenderCardAnalyticsUtils.getAnalyticsSList$default(this, trackingContent, null, 2, null);
        String analyticParkName = getAnalyticParkName(trackingContent.getProductContentId(), trackingContent.getParkName());
        String status = getStatus(this.recommenderThemer, Boolean.valueOf(trackingContent.isOnboarded()), null);
        String strValueOf = String.valueOf(ChronoUnit.DAYS.between(TimeExtensionsKt.toLocalDate(this.time), DateExtensionsKt.toLocalDate(trackingContent.getSelectedDate(), this.time)));
        String analyticsLinkTypeString = clickTypeInfo.toAnalyticsLinkTypeString();
        LocalDate localDate = DateExtensionsKt.toLocalDate(trackingContent.getSelectedDate(), this.time);
        String string = analyticsSList$default.toString();
        return new RecommenderBundleBannerPressedContextMap(analyticsLinkTypeString, analyticParkName, trackingContent.getOneSourceID(), trackingContent.getFacilityName(), string, localDate, status, strValueOf).build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0040 A[RETURN] */
    private final String getAnalyticParkName(String productContentId, String selectedPark) {
        String strAppendIfNotPresent;
        if (productContentId == null || (strAppendIfNotPresent = StringExtensionsKt.appendIfNotPresent(productContentId, RecommenderConstants.THEME_PARK_FACILITY_SUFFIX)) == null) {
            strAppendIfNotPresent = "";
        }
        switch (strAppendIfNotPresent) {
            case "80007944;entityType=theme-park":
                return "Magic Kingdom Park";
            case "80007998;entityType=theme-park":
                return "Disney's Hollywood Studios";
            case "80007823;entityType=theme-park":
                return "Disney's Animal Kingdom Theme Park";
            case "80007838;entityType=theme-park":
                return "EPCOT";
            default:
                return selectedPark;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getAnalyticsSection(RecommenderLLBundleContent.BundleBannerStates state) throws NoWhenBranchMatchedException {
        if (state == null) {
            return null;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
            case 2:
            case 5:
            case 6:
                return "Booked";
            case 3:
            case 4:
                return RecommenderBundleBannerAnalyticsConstants.RECOMMENDATION_SECTION;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getAnalyticsType(RecommenderLLBundleContent.BundleBannerStates state, Boolean isDayOf) throws NoWhenBranchMatchedException {
        if (state == null || isDayOf == null) {
            return null;
        }
        String str = isDayOf.booleanValue() ? RecommenderBundleBannerAnalyticsConstants.DAY_OF_TYPE : RecommenderBundleBannerAnalyticsConstants.PRE_ARRIVAL_TYPE;
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        String str2 = RecommenderBundleBannerAnalyticsConstants.PURCHASE_TYPE;
        switch (i) {
            case 1:
                if (!isDayOf.booleanValue()) {
                    str2 = RecommenderBundleBannerAnalyticsConstants.PRE_AVAILABLE_TYPE;
                }
                break;
            case 2:
            case 4:
                str2 = RecommenderBundleBannerAnalyticsConstants.RES_AVAILABLE_TYPE;
                break;
            case 3:
                break;
            case 5:
            case 6:
                str2 = RecommenderBundleBannerAnalyticsConstants.RES_FULL_TYPE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return str + str2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public SList1 getAnalyticsSList(@Nullable RecommenderTrackingContent trackingContent, @Nullable Integer order) throws NoWhenBranchMatchedException {
        RecommenderLLBundleContent.BundleBannerStates state;
        RecommenderTrackingContent.BundleBannerTrackingContent bundleBannerTrackingContent = trackingContent instanceof RecommenderTrackingContent.BundleBannerTrackingContent ? (RecommenderTrackingContent.BundleBannerTrackingContent) trackingContent : null;
        String analyticsType = getAnalyticsType(bundleBannerTrackingContent != null ? bundleBannerTrackingContent.getState() : null, bundleBannerTrackingContent != null ? Boolean.valueOf(bundleBannerTrackingContent.isDayOf()) : null);
        String analyticsSection = getAnalyticsSection(bundleBannerTrackingContent != null ? bundleBannerTrackingContent.getState() : null);
        SList1.Builder builder = new SList1.Builder();
        if (order == null) {
            order = bundleBannerTrackingContent != null ? Integer.valueOf(bundleBannerTrackingContent.getOrderIndex()) : null;
        }
        SList1.Builder builderOneSourceId = builder.order(order).type(analyticsType).moduleTitle(bundleBannerTrackingContent != null ? bundleBannerTrackingContent.getModuleTitle() : null).subOrder(bundleBannerTrackingContent != null ? Integer.valueOf(bundleBannerTrackingContent.getSubOrderIndex()) : null).oneSourceId(bundleBannerTrackingContent != null ? bundleBannerTrackingContent.getOneSourceID() : null);
        if (bundleBannerTrackingContent != null && (state = bundleBannerTrackingContent.getState()) != null) {
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                    if (!bundleBannerTrackingContent.isDayOf()) {
                        builderOneSourceId.bookedEntitlementStatus("N");
                        builderOneSourceId.section(RecommenderBundleBannerAnalyticsConstants.RECOMMENDATION_SECTION);
                    } else {
                        builderOneSourceId.bookedEntitlementStatus(bundleBannerTrackingContent.getEntitlement());
                        builderOneSourceId.mustDo(bundleBannerTrackingContent.getMustDo());
                        builderOneSourceId.section(analyticsSection);
                    }
                    break;
                case 2:
                    builderOneSourceId.section(analyticsSection);
                    builderOneSourceId.bookedEntitlementStatus(bundleBannerTrackingContent.getEntitlement());
                    break;
                case 3:
                    builderOneSourceId.bookedEntitlementStatus("N");
                    builderOneSourceId.section(analyticsSection);
                    break;
                case 4:
                case 5:
                case 6:
                    builderOneSourceId.bookedEntitlementStatus(bundleBannerTrackingContent.getEntitlement());
                    builderOneSourceId.mustDo(bundleBannerTrackingContent.getMustDo());
                    builderOneSourceId.section(analyticsSection);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return builderOneSourceId.build();
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public MAAnalyticsEventString getEventString(@Nullable RecommenderTrackingContent trackingContent) {
        return new MAAnalyticsEventString(MapsKt.emptyMap());
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public String getProductString(@Nullable MAAnalyticsEventString analyticsEvents) {
        return "";
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public /* bridge */ String getStatus(@NotNull RecommenderThemer recommenderThemer, @Nullable Boolean bool, @Nullable VQTypeEnum vQTypeEnum) {
        return super.getStatus(recommenderThemer, bool, vQTypeEnum);
    }

    public final void trackBannerClick(@NotNull RecommenderTrackingContent.BundleBannerTrackingContent trackingContent, @NotNull RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        Intrinsics.checkNotNullParameter(trackingContent, "trackingContent");
        Intrinsics.checkNotNullParameter(clickTypeInfo, "clickTypeInfo");
        this.analyticsHelper.b("ItineraryCardClick", buildBannerPressedContextMap(trackingContent, clickTypeInfo));
    }
}

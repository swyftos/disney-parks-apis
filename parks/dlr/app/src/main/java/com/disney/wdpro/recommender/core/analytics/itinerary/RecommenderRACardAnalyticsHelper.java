package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsHelper;
import com.disney.wdpro.recommender.core.analytics.itinerary.maps.RecommenderRACardPressedContextMap;
import com.disney.wdpro.recommender.core.extensions.DateExtensionsKt;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000e\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ+\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010\"\u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010#J#\u0010'\u001a\u00020&2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001d2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderCardAnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/commons/x;)V", "", "", "raBullets", "raType", "getAnalyticsType", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "productContentId", "selectedPark", "getAnalyticParkName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;", "trackingContent", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "clickTypeInfo", "", "trackRACardClick", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)V", "buildRecommenderRACardPressedContextMap", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent$RACardTrackingContent;Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;)Ljava/util/Map;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getEventString", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;)Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "analyticsEvents", "getProductString", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;)Ljava/lang/String;", "", RecommenderThemerConstants.ORDER, "Lcom/disney/wdpro/recommender/core/model/SList1;", "getAnalyticsSList", "(Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;Ljava/lang/Integer;)Lcom/disney/wdpro/recommender/core/model/SList1;", "getSlistTypeString", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/commons/x;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderRACardAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderRACardAnalyticsHelper.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n126#2:144\n153#2,3:145\n1#3:148\n*S KotlinDebug\n*F\n+ 1 RecommenderRACardAnalyticsHelper.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderRACardAnalyticsHelper\n*L\n70#1:144\n70#1:145,3\n*E\n"})
public final class RecommenderRACardAnalyticsHelper implements RecommenderCardAnalyticsUtils {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Inject
    public RecommenderRACardAnalyticsHelper(@NotNull k kVar, @NotNull RecommenderThemer recommenderThemer, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.recommenderThemer = recommenderThemer;
        this.time = xVar;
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

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    private final String getAnalyticsType(Map<String, String> raBullets, String raType) {
        String str;
        if (raBullets.isEmpty()) {
            return RecommenderRACardAnalyticsConstants.RA_TYPE + (raType != null ? getSlistTypeString(raType) : null);
        }
        ArrayList arrayList = new ArrayList(raBullets.size());
        Iterator<Map.Entry<String, String>> it = raBullets.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            int iHashCode = key.hashCode();
            if (iHashCode == 2747) {
                str = "VQ";
                if (!key.equals("VQ")) {
                    str = "";
                }
            } else if (iHashCode != 70663) {
                if (iHashCode != 72585) {
                    str = "";
                } else {
                    str = RecommenderRACardAnalyticsConstants.INDIVIDUAL_LIGHTNING_LANE;
                    if (!key.equals(RecommenderRACardAnalyticsConstants.INDIVIDUAL_LIGHTNING_LANE)) {
                        str = "";
                    }
                }
            } else if (key.equals("GLL")) {
                str = RecommenderRACardAnalyticsConstants.GENIE_PLUS;
            } else {
                str = "";
            }
            arrayList.add(str);
        }
        return RecommenderRACardAnalyticsConstants.RA_TYPE + CollectionsKt.joinToString$default(arrayList, "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEventString$lambda$0(MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("gexp", "");
        builder.addEvent("multiple", "");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Map<String, String> buildRecommenderRACardPressedContextMap(@Nullable RecommenderTrackingContent.RACardTrackingContent trackingContent, @NotNull RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        Date selectedDate;
        Date selectedDate2;
        Intrinsics.checkNotNullParameter(clickTypeInfo, "clickTypeInfo");
        LocalDate localDate = null;
        String productString = getProductString(getEventString(null));
        SList1 analyticsSList$default = RecommenderCardAnalyticsUtils.getAnalyticsSList$default(this, trackingContent, null, 2, null);
        String analyticParkName = getAnalyticParkName(trackingContent != null ? trackingContent.getProductContentId() : null, trackingContent != null ? trackingContent.getSelectedPark() : null);
        String strValueOf = String.valueOf(ChronoUnit.DAYS.between(TimeExtensionsKt.toLocalDate(this.time), (trackingContent == null || (selectedDate2 = trackingContent.getSelectedDate()) == null) ? null : DateExtensionsKt.toLocalDate(selectedDate2, this.time)));
        String status = getStatus(this.recommenderThemer, trackingContent != null ? trackingContent.isOnboarded() : null, trackingContent != null ? trackingContent.getVqTypeEnum() : null);
        if (trackingContent != null && (selectedDate = trackingContent.getSelectedDate()) != null) {
            localDate = DateExtensionsKt.toLocalDate(selectedDate, this.time);
        }
        return new RecommenderRACardPressedContextMap(productString, localDate, clickTypeInfo.toAnalyticsLinkTypeString(), analyticParkName, analyticsSList$default.toString(), status, strValueOf).build();
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public SList1 getAnalyticsSList(@Nullable RecommenderTrackingContent trackingContent, @Nullable Integer order) {
        String analyticsType;
        Intrinsics.checkNotNull(trackingContent, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent.RACardTrackingContent");
        RecommenderTrackingContent.RACardTrackingContent rACardTrackingContent = (RecommenderTrackingContent.RACardTrackingContent) trackingContent;
        Map<String, String> raBullets = rACardTrackingContent.getRaBullets();
        if (raBullets == null || (analyticsType = getAnalyticsType(raBullets, rACardTrackingContent.getRecommendedActivityType())) == null) {
            analyticsType = "";
        }
        return new SList1.Builder().order(Integer.valueOf(rACardTrackingContent.getOrderIndex())).type(analyticsType).moduleTitle(RecommenderRACardAnalyticsConstants.RECOMMENDED_ACTIVITY).subOrder(Integer.valueOf(rACardTrackingContent.getSubOrderIndex())).section(RecommenderRACardAnalyticsConstants.RA_SECTION).oneSourceId("multiple").bookedEntitlementStatus("N").mustDo("N").partySizeMakeupData(rACardTrackingContent.getPartySizeMakeup()).build();
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public MAAnalyticsEventString getEventString(@Nullable RecommenderTrackingContent trackingContent) {
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: l50.e
            public final Object invoke(Object obj) {
                return RecommenderRACardAnalyticsHelper.getEventString$lambda$0((MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public String getProductString(@Nullable MAAnalyticsEventString analyticsEvents) {
        return StringsKt.replace$default(MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gexp", "multiple", 0, "", (Function1) null, 16, (Object) null) + RecommenderConstants.SEMI_COLON, StringUtils.STRING_ZERO, RecommenderConstants.SEMI_COLON, false, 4, (Object) null);
    }

    @Nullable
    public final String getSlistTypeString(@NotNull String raType) {
        Intrinsics.checkNotNullParameter(raType, "raType");
        int iHashCode = raType.hashCode();
        if (iHashCode != 203539815) {
            if (iHashCode != 401546091) {
                if (iHashCode == 860435658 && raType.equals(RecommenderRACardAnalyticsConstants.RACardTypes.RA_TYPE_NEEDS_ONBOARDING_CHANGED_PARK_PASS)) {
                    return RecommenderRACardAnalyticsConstants.RACardValues.RA_VALUE_ONBOARD_CHANGED_PARK_PASS;
                }
            } else if (raType.equals(RecommenderRACardAnalyticsConstants.RACardTypes.RA_TYPE_NEEDS_ONBOARDING_DAY_OF)) {
                return RecommenderRACardAnalyticsConstants.RACardValues.RA_VALUE_NEEDS_ONBOARDING_DAY_OF;
            }
        } else if (raType.equals(RecommenderRACardAnalyticsConstants.RACardTypes.NEEDS_ONBOARDING_PREARRIVAL)) {
            return RecommenderRACardAnalyticsConstants.RACardValues.RA_VALUE_NEEDS_ONBOARDING_PREARRIVAL;
        }
        return raType;
    }

    @Override // com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderCardAnalyticsUtils
    @NotNull
    public /* bridge */ String getStatus(@NotNull RecommenderThemer recommenderThemer, @Nullable Boolean bool, @Nullable VQTypeEnum vQTypeEnum) {
        return super.getStatus(recommenderThemer, bool, vQTypeEnum);
    }

    public final void trackRACardClick(@Nullable RecommenderTrackingContent.RACardTrackingContent trackingContent, @NotNull RecommenderAnalyticsCardClickTypeInfo clickTypeInfo) {
        Intrinsics.checkNotNullParameter(clickTypeInfo, "clickTypeInfo");
        this.analyticsHelper.b("ItineraryCardClick", buildRecommenderRACardPressedContextMap(trackingContent, clickTypeInfo));
    }
}

package com.disney.wdpro.ma.orion.ui.experiences.dining.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningMobileOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningReservation;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningWalkUp;
import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceFacilityPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps.OrionDiningMobileOrderPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps.OrionDiningReservationPressedContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.dining.analytics.maps.OrionDiningWalkUpListJoinListPressedContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u0000 U2\u00020\u0001:\u0001UB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJO\u0010)\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*J_\u00106\u001a\u00020(2\u0006\u0010+\u001a\u00020\u00112\b\u0010%\u001a\u0004\u0018\u00010 2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u001d¢\u0006\u0004\b6\u00107Jm\u0010A\u001a\u00020(2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00112\u0006\u0010%\u001a\u00020 2\u0006\u00100\u001a\u00020/2\u0006\u0010<\u001a\u00020\u00112\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010@\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0011¢\u0006\u0004\bA\u0010BJy\u0010H\u001a\u00020(2\u0006\u0010D\u001a\u00020C2\u0006\u0010:\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020 2\u0006\u00100\u001a\u00020/2\b\u0010E\u001a\u0004\u0018\u00010\u00112\b\u0010F\u001a\u0004\u0018\u00010\u00112\u0006\u0010?\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010@\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0011¢\u0006\u0004\bH\u0010IJy\u0010N\u001a\u00020(2\u0006\u0010K\u001a\u00020J2\u0006\u0010:\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020 2\u0006\u00100\u001a\u00020/2\b\u0010L\u001a\u0004\u0018\u00010\u00142\b\u0010M\u001a\u0004\u0018\u00010\u00142\u0006\u0010?\u001a\u00020\u00112\u0006\u0010G\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010@\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0011¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010RR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010SR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010T¨\u0006V"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "searchDataFactory", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceSListHelper;", "orionDiningExperienceSListHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceSListHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Ljava/time/LocalDateTime;", "", "getDurationInMinutesFromCurrentTime", "(Ljava/time/LocalDateTime;)Ljava/lang/String;", "Ljava/time/LocalTime;", "(Ljava/time/LocalTime;)Ljava/lang/String;", "toLocalDateTimeOrNull", "(Ljava/lang/String;)Ljava/time/LocalDateTime;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;", "getSListType", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;)Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;", "experience", "", "isAvailable", "isBooked", "", MooPath.PATH_PLACE_ORDER, "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchData", "section", "partySize", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "trackActionDiningExperienceClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;ZZILcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "parkName", "isOnboarded", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", OrionDeepLinkConstants.PAM_EXPERIENCES, "Ljava/time/LocalDate;", "searchDate", "callingClassName", "preferredSection", "moreSection", "closedSection", "isLightningLaneEnabled", "trackStateTipBoardDiningScreenLoad", "(Ljava/lang/String;Ljava/lang/Integer;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;", "walkUp", "dineExperienceName", "isPreferred", "waitTime", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "viewType", "oneSourceId", "suborder", "trackActionWalkUpListJoinListCtaClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningWalkUp;Ljava/lang/String;ZLjava/lang/String;ILjava/time/LocalDate;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;Ljava/lang/String;IILjava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;", "res", "diningAvailableTime", "displayNextAvailableTime", "isPreExistingPlan", "trackActionDiningReservationCtaClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningReservation;Ljava/lang/String;Ljava/lang/String;ZILjava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIILjava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;", "mobileOrder", "activityStartTime", "activityEndTime", "trackActionDiningMobileOrderCtaClicked", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningMobileOrder;Ljava/lang/String;Ljava/lang/String;ZILjava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;ZIILjava/lang/String;)V", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceSListHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDiningExperienceAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDiningExperienceAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,318:1\n1563#2:319\n1634#2,3:320\n1563#2:323\n1634#2,3:324\n774#2:327\n865#2,2:328\n1#3:330\n*S KotlinDebug\n*F\n+ 1 OrionDiningExperienceAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/analytics/OrionDiningExperienceAnalyticsHelper\n*L\n90#1:319\n90#1:320,3\n96#1:323\n96#1:324,3\n111#1:327\n111#1:328,2\n*E\n"})
public final class OrionDiningExperienceAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String ACTION_DINING_RESERVE_MAKE_RESERVATION = "DiningReservation_MakeAReservation";

    @NotNull
    private static final String ACTION_DINING_RESERVE_NEW_RESERVATION = "DiningReservation_NewReservation";

    @NotNull
    private static final String ACTION_MOBILE_ORDER_NEW_ORDER = "MobileOrder_NewOrder";

    @NotNull
    private static final String ACTION_MOBILE_ORDER_ORDER_FOOD = "MobileOrder_OrderFood";

    @NotNull
    private static final String ACTION_WALKUP_LIST_JOIN_LIST = "WalkUpList_JoinList";

    @NotNull
    private final OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @NotNull
    private final OrionDiningExperienceSListHelper orionDiningExperienceSListHelper;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final MAAnalyticsSearchDataFactory searchDataFactory;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionDiningExperienceAnalyticsHelper(@NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull x xVar, @NotNull k kVar, @NotNull OrionDiningExperienceSListHelper orionDiningExperienceSListHelper, @NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        super(kVar);
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "searchDataFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionDiningExperienceSListHelper, "orionDiningExperienceSListHelper");
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "globalCtaAnalyticsHelper");
        this.searchDataFactory = mAAnalyticsSearchDataFactory;
        this.time = xVar;
        this.orionDiningExperienceSListHelper = orionDiningExperienceSListHelper;
        this.productStringHelper = orionExperienceProductStringHelper;
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
    }

    private final String getDurationInMinutesFromCurrentTime(LocalDateTime localDateTime) {
        String strValueOf;
        return (localDateTime == null || (strValueOf = String.valueOf(Duration.between(TimeExtensionsKt.toLocalDateTime(this.time), localDateTime).toMinutes())) == null) ? "" : strValueOf;
    }

    private final MAAnalyticsSList.Companion.Type getSListType(OrionDiningExperience orionDiningExperience) {
        if (orionDiningExperience.getWalkUp() != null) {
            return MAAnalyticsSList.Companion.Type.WALK_UP;
        }
        if (orionDiningExperience.getMobileOrder() != null) {
            return MAAnalyticsSList.Companion.Type.MO;
        }
        return orionDiningExperience.getDine() != null ? MAAnalyticsSList.Companion.Type.TSR : MAAnalyticsSList.Companion.Type.DINE;
    }

    private final LocalDateTime toLocalDateTimeOrNull(String str) {
        if (str != null) {
            try {
                return LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), LocalTime.parse(str));
            } catch (DateTimeParseException unused) {
            }
        }
        return null;
    }

    public final void trackActionDiningExperienceClicked(@NotNull OrionDiningExperience experience, boolean isAvailable, boolean isBooked, int order, @NotNull MAAnalyticsSearchData searchData, @NotNull String section, @Nullable Integer partySize, @NotNull OrionFacilityInfo facilityInfo) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        String availableDiningProductString = this.productStringHelper.getAvailableDiningProductString(experience, null);
        String name = experience.getName();
        boolean z = isAvailable && availableDiningProductString.length() > 0;
        MAAnalyticsSList.Companion.Type type = MAAnalyticsSList.Companion.Type.DINE;
        String value = OrionCommonAnalyticsKt.getViewType(experience).getValue();
        OrionDiningWalkUp walkUp = experience.getWalkUp();
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.ACTION_PRODUCT_DETAILS, new OrionExperienceFacilityPressedContextMap(name, availableDiningProductString, z, isBooked, order, section, searchData, "", facilityInfo, type, value, partySize, walkUp != null ? walkUp.getWaitTime() : null, null, 8192, null).build());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackActionDiningMobileOrderCtaClicked(@NotNull OrionDiningMobileOrder mobileOrder, @NotNull String dineExperienceName, @NotNull String parkName, boolean isPreferred, int partySize, @NotNull LocalDate searchDate, @Nullable LocalTime activityStartTime, @Nullable LocalTime activityEndTime, @NotNull String oneSourceId, boolean isPreExistingPlan, int order, int suborder, @NotNull String section) throws NoWhenBranchMatchedException {
        String str;
        Intrinsics.checkNotNullParameter(mobileOrder, "mobileOrder");
        Intrinsics.checkNotNullParameter(dineExperienceName, "dineExperienceName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(section, "section");
        if (activityStartTime != null) {
            if (activityEndTime != null) {
                str = getDurationInMinutesFromCurrentTime(activityStartTime) + " - " + getDurationInMinutesFromCurrentTime(activityEndTime) + " Minutes";
            } else {
                str = "";
            }
            getAnalyticsHelper().b(isPreExistingPlan ? ACTION_MOBILE_ORDER_NEW_ORDER : ACTION_MOBILE_ORDER_ORDER_FOOD, new OrionDiningMobileOrderPressedContextMap(dineExperienceName, parkName, isPreferred, partySize, MAAnalyticsSearchDataFactory.create$default(this.searchDataFactory, LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), activityStartTime), (LocalDateTime) null, searchDate, 2, (Object) null), oneSourceId, str, getDurationInMinutesFromCurrentTime(activityStartTime), getDurationInMinutesFromCurrentTime(activityStartTime), isPreExistingPlan, this.orionDiningExperienceSListHelper.getMobileOrderPressedSList(mobileOrder, order, suborder, section, activityStartTime, isPreferred, getDurationInMinutesFromCurrentTime(activityStartTime), oneSourceId, Integer.valueOf(partySize)).toString()).build());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackActionDiningReservationCtaClicked(@NotNull OrionDiningReservation res, @NotNull String dineExperienceName, @NotNull String parkName, boolean isPreferred, int partySize, @NotNull LocalDate searchDate, @Nullable String diningAvailableTime, @Nullable String displayNextAvailableTime, @NotNull String oneSourceId, boolean isPreExistingPlan, int order, int suborder, @NotNull String section) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(res, "res");
        Intrinsics.checkNotNullParameter(dineExperienceName, "dineExperienceName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(section, "section");
        LocalTime origNextAvailableTime = res.getOrigNextAvailableTime();
        if (origNextAvailableTime != null) {
            LocalDateTime localDateTimeOrNull = toLocalDateTimeOrNull(diningAvailableTime);
            getAnalyticsHelper().b(isPreExistingPlan ? ACTION_DINING_RESERVE_NEW_RESERVATION : ACTION_DINING_RESERVE_MAKE_RESERVATION, new OrionDiningReservationPressedContextMap(dineExperienceName, parkName, isPreferred, partySize, MAAnalyticsSearchDataFactory.create$default(this.searchDataFactory, localDateTimeOrNull, (LocalDateTime) null, searchDate, 2, (Object) null), oneSourceId, displayNextAvailableTime, getDurationInMinutesFromCurrentTime(localDateTimeOrNull), isPreExistingPlan, this.orionDiningExperienceSListHelper.getDiningReservationCTAPressedSList(res, order, suborder, section, origNextAvailableTime, isPreferred, getDurationInMinutesFromCurrentTime(localDateTimeOrNull), oneSourceId, Integer.valueOf(partySize)).toString()).build());
        }
    }

    public final void trackActionWalkUpListJoinListCtaClicked(@NotNull OrionDiningWalkUp walkUp, @NotNull String dineExperienceName, boolean isPreferred, @NotNull String parkName, int partySize, @NotNull LocalDate searchDate, @NotNull String waitTime, @NotNull AnalyticsViewType viewType, @NotNull String oneSourceId, int order, int suborder, @NotNull String section) {
        LocalDateTime localDateTimePlusMinutes;
        Intrinsics.checkNotNullParameter(walkUp, "walkUp");
        Intrinsics.checkNotNullParameter(dineExperienceName, "dineExperienceName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(section, "section");
        Long longOrNull = StringsKt.toLongOrNull(waitTime);
        if (longOrNull != null) {
            localDateTimePlusMinutes = TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull.longValue());
        } else {
            localDateTimePlusMinutes = null;
        }
        LocalDateTime localDateTime = localDateTimePlusMinutes;
        if (localDateTime != null) {
            MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.searchDataFactory, localDateTime, (LocalDateTime) null, searchDate, 2, (Object) null);
            OrionDiningExperienceSListHelper orionDiningExperienceSListHelper = this.orionDiningExperienceSListHelper;
            LocalTime localTime = localDateTime.toLocalTime();
            Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
            getAnalyticsHelper().b(ACTION_WALKUP_LIST_JOIN_LIST, new OrionDiningWalkUpListJoinListPressedContextMap(dineExperienceName, isPreferred, parkName, partySize, mAAnalyticsSearchDataCreate$default, waitTime, localDateTime, oneSourceId, viewType, orionDiningExperienceSListHelper.getDiningWalkUpPressedSList(walkUp, order, suborder, section, localTime, isPreferred, oneSourceId, walkUp.getPreExistingPlan(), Integer.valueOf(partySize)).toString(), walkUp.getPreExistingPlan()).build());
        }
    }

    public final void trackStateTipBoardDiningScreenLoad(@NotNull String parkName, @Nullable Integer partySize, boolean isOnboarded, @NotNull OrionDiningExperiences experiences, @NotNull LocalDate searchDate, @NotNull String callingClassName, @NotNull String preferredSection, @NotNull String moreSection, @NotNull String closedSection, boolean isLightningLaneEnabled) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(experiences, OrionDeepLinkConstants.PAM_EXPERIENCES);
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(preferredSection, "preferredSection");
        Intrinsics.checkNotNullParameter(moreSection, "moreSection");
        Intrinsics.checkNotNullParameter(closedSection, "closedSection");
        List availableDining = experiences.getAvailableDining();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableDining, 10));
        Iterator it = availableDining.iterator();
        while (it.hasNext()) {
            arrayList.add(this.productStringHelper.getAvailableDiningProductString((OrionDiningExperience) it.next(), partySize));
        }
        List preferredDining = experiences.getPreferredDining();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferredDining, 10));
        Iterator it2 = preferredDining.iterator();
        while (it2.hasNext()) {
            arrayList2.add(this.productStringHelper.getAvailableDiningProductString((OrionDiningExperience) it2.next(), partySize));
        }
        String sListsForDining = this.orionDiningExperienceSListHelper.getSListsForDining(experiences, preferredSection, moreSection, closedSection, partySize);
        String sList2ValueForLightningLane = this.orionDiningExperienceSListHelper.getSList2ValueForLightningLane(isLightningLaneEnabled);
        List listPlus = CollectionsKt.plus(arrayList2, arrayList);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : listPlus) {
            if (((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(isOnboarded);
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(OrionExperienceAnalyticsConstants.VALUE_TIPBOARD_DINING_PAGE_NAME, callingClassName, new OrionExperienceAnalyticsScreenLoadContextMap(parkName, analyticsOnboardingStatus, strJoinToString$default, "", str, experiences.getAvailableDining().size() + experiences.getPreferredDining().size(), sListsForDining, sList2ValueForLightningLane, null).build());
    }

    private final String getDurationInMinutesFromCurrentTime(LocalTime localTime) {
        String strValueOf;
        return (localTime == null || (strValueOf = String.valueOf(Duration.between(TimeExtensionsKt.toLocalDateTime(this.time).toLocalTime(), localTime).toMinutes())) == null) ? "" : strValueOf;
    }
}

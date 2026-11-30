package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.maps.OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.analytics.maps.OrionFlexModsReviewAnalyticsContinueContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsConstants;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJM\u0010*\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020 2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020)2\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020)¢\u0006\u0004\b2\u0010-Jk\u0010:\u001a\u00020)2\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000b2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u00106\u001a\u00020'2\u0006\u00108\u001a\u0002072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010&\u001a\u00020%2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010<R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010=R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010>R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010?R\u0016\u0010@\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/OrionFlexModsReviewDetailsAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/analytics/k;Ljava/lang/String;)V", "Ljava/time/LocalDateTime;", ServicesConstants.URL_PARAM_MENU_START_TIME, "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_END_TIME, "originalOSID", "originalExperienceName", "facilityOSID", "facilityName", "getAnalyticsChangeDetailString", "(Ljava/time/LocalDateTime;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "getIneligibleReasonGroup", "(Ljava/util/List;)Ljava/lang/String;", "oneSourceId", "changeDetail", "", "eligibilityNum", "ineligibilityNum", "ineligibleReason", "numOfSelectedGuests", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "navData", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "facility", "", "trackStateReviewScreenLoad", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;)V", "trackStateReviewSeeImportantDetails", "()V", "", "isExpanded", "trackStateReviewPlansDuringThisTime", "(Z)V", "trackActionChangeParty", "productId", "friendlyExperienceName", "eligibleGuests", "originalFacilityInfo", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;", "originalPlanData", "location", "trackStateReviewContinue", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Ljava/lang/String;", "pageLoadTime", "Ljava/time/LocalDateTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/OrionFlexModsReviewDetailsAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1491#2:209\n1516#2,3:210\n1519#2,3:220\n382#3,7:213\n126#4:223\n153#4,3:224\n1#5:227\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/analytics/OrionFlexModsReviewDetailsAnalyticsHelper\n*L\n62#1:209\n62#1:210,3\n62#1:220,3\n62#1:213,7\n64#1:223\n64#1:224,3\n*E\n"})
public final class OrionFlexModsReviewDetailsAnalyticsHelper extends OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final String callingClass;

    @NotNull
    private LocalDateTime pageLoadTime;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionFlexModsReviewDetailsAnalyticsHelper(@NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull k kVar, @MACallingClass @NotNull String str) {
        super(kVar);
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        this.productStringHelper = orionExperienceProductStringHelper;
        this.time = xVar;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.callingClass = str;
        this.pageLoadTime = TimeExtensionsKt.toLocalDateTime(xVar);
    }

    @NotNull
    public final String getAnalyticsChangeDetailString(@NotNull LocalDateTime startTime, @NotNull LocalTime endTime, @NotNull String originalOSID, @NotNull String originalExperienceName, @NotNull String facilityOSID, @NotNull String facilityName) {
        Intrinsics.checkNotNullParameter(startTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
        Intrinsics.checkNotNullParameter(endTime, ServicesConstants.URL_PARAM_MENU_END_TIME);
        Intrinsics.checkNotNullParameter(originalOSID, "originalOSID");
        Intrinsics.checkNotNullParameter(originalExperienceName, "originalExperienceName");
        Intrinsics.checkNotNullParameter(facilityOSID, "facilityOSID");
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        DateTimeFormatter analyticsHourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getAnalyticsHourMinsAMPMPattern();
        return "Existing_" + originalOSID + "_" + originalExperienceName + "_" + startTime.format(analyticsHourMinsAMPMPattern) + ":Select_" + facilityOSID + "_" + facilityName + "_" + endTime.format(analyticsHourMinsAMPMPattern);
    }

    @NotNull
    public final String getIneligibleReasonGroup(@NotNull List<OrionGuestModel> ineligibleGuests) {
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : ineligibleGuests) {
            OrionGuestModel.PartyIneligibleReasonInfo ineligibleReason = ((OrionGuestModel) obj).getIneligibleReason();
            String reason = ineligibleReason != null ? ineligibleReason.getReason() : null;
            Object arrayList = linkedHashMap.get(reason);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(reason, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList2.add(entry.getKey() + ":" + ((Collection) entry.getValue()).size());
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    public final void trackActionChangeParty() {
        getAnalyticsHelper().b("Review_ChangeParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusModify"), TuplesKt.to("flow.name", "Genie_Plus_Modification")}));
    }

    public final void trackStateReviewContinue(@NotNull String productId, @NotNull String friendlyExperienceName, @NotNull List<OrionGuestModel> eligibleGuests, @NotNull List<OrionGuestModel> ineligibleGuests, @NotNull OrionFlexModsFacilityInfo originalFacilityInfo, @NotNull MAItinerary.MAEntitlementPlan originalPlanData, @Nullable LocalTime startTime, @NotNull OrionFlexModsReviewDetailsNavData navData, @NotNull String location, @NotNull String changeDetail) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(friendlyExperienceName, "friendlyExperienceName");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(originalFacilityInfo, "originalFacilityInfo");
        Intrinsics.checkNotNullParameter(originalPlanData, "originalPlanData");
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(changeDetail, "changeDetail");
        String durationInMinutesFrom = getDurationInMinutesFrom(LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), navData.getAvailTime()), this.pageLoadTime);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(navData.getAvailTime().getMinute()), (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        String str = "Eligible:" + eligibleGuests.size() + ",Ineligible:" + ineligibleGuests.size();
        String ineligibleReasonGroup = getIneligibleReasonGroup(ineligibleGuests);
        if (ineligibleReasonGroup.length() > 0) {
            str = str + "," + ineligibleReasonGroup;
        }
        String str2 = str;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str3 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String str4 = navData.getAvailTime().format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        OrionFlex orionFlex = navData.getOrionFlex();
        getAnalyticsHelper().b(OrionFlexModsReviewDetailsAnalyticsConstants.ACTION_REVIEW_CONFIRM, new OrionFlexModsReviewAnalyticsContinueContextMap(productId, friendlyExperienceName, eligibleGuests, originalFacilityInfo, originalPlanData, startTime, str3, str4, durationInMinutesFrom, searchWindowDays, navData, location, orionFlex != null ? OrionExperienceProductStringHelper.getFlexProductString$default(this.productStringHelper, orionFlex, navData.getFacilityInfo(), Integer.valueOf(originalPlanData.getGuests().size()), null, 8, null) : null, navData.getOrionFlex() != null ? String.valueOf(this.productStringHelper.getFlexEvents(navData.getOrionFlex())) : null, str2, changeDetail).build());
    }

    public final void trackStateReviewPlansDuringThisTime(boolean isExpanded) {
        getAnalyticsHelper().b(isExpanded ? "Review_PlansDuringThisTimeExpand" : "Review_PlansDuringThisTimeClose", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusModify"), TuplesKt.to("flow.name", "Genie_Plus_Modification")}));
    }

    public final void trackStateReviewScreenLoad(@NotNull String oneSourceId, @NotNull String changeDetail, int eligibilityNum, int ineligibilityNum, @NotNull String ineligibleReason, int numOfSelectedGuests, @NotNull OrionFlexModsReviewDetailsNavData navData, @NotNull OrionFlexModsFacilityInfo facility) {
        LocalDateTime localDateTimeOf;
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(changeDetail, "changeDetail");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(facility, "facility");
        String durationInMinutesFrom = getDurationInMinutesFrom(LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), navData.getAvailTime()), this.pageLoadTime);
        String string = navData.getAvailTime().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() > 0) {
            String string2 = navData.getAvailTime().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Long longOrNull = StringsKt.toLongOrNull(string2);
            if (longOrNull != null) {
                localDateTimeOf = TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull.longValue());
            } else {
                localDateTimeOf = null;
            }
        } else {
            localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), navData.getAvailTime());
        }
        if (localDateTimeOf == null) {
            localDateTimeOf = TimeExtensionsKt.toLocalDateTime(this.time);
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        String str = "Eligible:" + eligibilityNum + ",Ineligible:" + ineligibilityNum;
        if (ineligibleReason.length() > 0) {
            str = str + "," + ineligibleReason;
        }
        String str2 = str;
        String experienceName = facility.getExperienceName();
        String parkName = facility.getParkName();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str3 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str4 = navData.getAvailTime().format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String str5 = navData.getModificationType().toBookingModificationType().name().equals(CreateFlexModificationOfferRequestBody.ModificationType.EXPERIENCE.toString()) ? OrionReviewAnalyticsConstants.LINK_TYPE_SWAP_EXPERIENCE : OrionReviewAnalyticsConstants.LINK_TYPE_SWAP_TIME;
        OrionFlex orionFlex = navData.getOrionFlex();
        getAnalyticsHelper().d(OrionReviewAnalyticsConstants.GENIE_PLUS_MODIFY_REVIEW, this.callingClass, new OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap(experienceName, oneSourceId, searchWindowDays, str3, durationInMinutesFrom, str4, parkName, str5, String.valueOf(numOfSelectedGuests), str2, orionFlex != null ? OrionExperienceProductStringHelper.getFlexProductString$default(this.productStringHelper, orionFlex, navData.getFacilityInfo(), Integer.valueOf(numOfSelectedGuests), null, 8, null) : null, navData.getOrionFlex() != null ? String.valueOf(this.productStringHelper.getFlexEvents(navData.getOrionFlex())) : null, changeDetail).build());
    }

    public final void trackStateReviewSeeImportantDetails() {
        getAnalyticsHelper().b("Review_ImportantDetails", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusModify"), TuplesKt.to("flow.name", "Genie_Plus_Modification")}));
    }
}

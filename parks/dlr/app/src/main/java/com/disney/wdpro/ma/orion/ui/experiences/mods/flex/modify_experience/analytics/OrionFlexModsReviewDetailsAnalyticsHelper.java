package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.services.ea.models.CreateFlexModificationOfferRequestBody;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceProductStringHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceSListHelper;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.maps.OrionExperienceServiceFailureContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModsFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.maps.OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.analytics.OrionReviewAnalyticsConstants;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B;\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\r2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJM\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\r2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020!2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b\u0018\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010-R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsReviewDetailsAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper;", "orionExperienceSListHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper;Lcom/disney/wdpro/analytics/k;Ljava/lang/String;)V", "callingClassName", "alertMessage", "alertTitle", "pageVariant", "state", "location", "", "trackStateReviewScreenLoad", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "getIneligibleReasonGroup", "(Ljava/util/List;)Ljava/lang/String;", "oneSourceId", "changeDetail", "", "eligibilityNum", "ineligibilityNum", "ineligibleReason", "numOfSelectedGuests", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;", "navData", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;", "facility", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ILcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/review_details/config/OrionFlexModsReviewDetailsNavData;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModsFacilityInfo;)V", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceSListHelper;", "Ljava/lang/String;", "Ljava/time/LocalDateTime;", "pageLoadTime", "Ljava/time/LocalDateTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsReviewDetailsAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsReviewDetailsAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsReviewDetailsAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1491#2:123\n1516#2,3:124\n1519#2,3:134\n382#3,7:127\n126#4:137\n153#4,3:138\n1#5:141\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsReviewDetailsAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsReviewDetailsAnalyticsHelper\n*L\n61#1:123\n61#1:124,3\n61#1:134,3\n61#1:127,7\n63#1:137\n63#1:138,3\n*E\n"})
public final class OrionFlexModsReviewDetailsAnalyticsHelper extends OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final String callingClass;

    @NotNull
    private final OrionExperienceSListHelper orionExperienceSListHelper;

    @NotNull
    private LocalDateTime pageLoadTime;

    @NotNull
    private final OrionExperienceProductStringHelper productStringHelper;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionFlexModsReviewDetailsAnalyticsHelper(@NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionExperienceSListHelper orionExperienceSListHelper, @NotNull k kVar, @MACallingClass @NotNull String str) {
        super(kVar);
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(orionExperienceSListHelper, "orionExperienceSListHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        this.productStringHelper = orionExperienceProductStringHelper;
        this.time = xVar;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.orionExperienceSListHelper = orionExperienceSListHelper;
        this.callingClass = str;
        this.pageLoadTime = TimeExtensionsKt.toLocalDateTime(xVar);
    }

    public static /* synthetic */ void trackStateReviewScreenLoad$default(OrionFlexModsReviewDetailsAnalyticsHelper orionFlexModsReviewDetailsAnalyticsHelper, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 32) != 0) {
            str6 = null;
        }
        orionFlexModsReviewDetailsAnalyticsHelper.trackStateReviewScreenLoad(str, str2, str3, str4, str5, str6);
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

    public final void trackStateReviewScreenLoad(@NotNull String callingClassName, @NotNull String alertMessage, @NotNull String alertTitle, @NotNull String pageVariant, @NotNull String state, @Nullable String location) {
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        Intrinsics.checkNotNullParameter(state, "state");
        getAnalyticsHelper().d(state, callingClassName, new OrionExperienceServiceFailureContextMap(pageVariant, alertMessage, alertTitle, location).build());
    }

    public final void trackStateReviewScreenLoad(@NotNull String oneSourceId, @NotNull String changeDetail, int eligibilityNum, int ineligibilityNum, @NotNull String ineligibleReason, int numOfSelectedGuests, @NotNull OrionFlexModsReviewDetailsNavData navData, @NotNull OrionFlexModsFacilityInfo facility) {
        LocalDateTime localDateTimeOf;
        String str;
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
        String str2 = "Eligible:" + eligibilityNum + ",Ineligible:" + ineligibilityNum;
        if (ineligibleReason.length() > 0) {
            str2 = str2 + "," + ineligibleReason;
        }
        String str3 = str2;
        String experienceName = facility.getExperienceName();
        String parkName = facility.getParkName();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str4 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str5 = navData.getAvailTime().format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        if (navData.getModificationType().toBookingModificationType().name().equals(CreateFlexModificationOfferRequestBody.ModificationType.EXPERIENCE.toString())) {
            str = OrionReviewAnalyticsConstants.LINK_TYPE_SWAP_EXPERIENCE;
        } else {
            str = OrionReviewAnalyticsConstants.LINK_TYPE_SWAP_TIME;
        }
        String str6 = str;
        OrionFlex orionFlex = navData.getOrionFlex();
        getAnalyticsHelper().d(OrionReviewAnalyticsConstants.GENIE_PLUS_MODIFY_REVIEW, this.callingClass, new OrionFlexModsModifyExperienceAnalyticsScreenLoadContextMap(experienceName, oneSourceId, searchWindowDays, str4, durationInMinutesFrom, str5, parkName, str6, String.valueOf(numOfSelectedGuests), str3, orionFlex != null ? OrionExperienceProductStringHelper.getFlexProductString$default(this.productStringHelper, orionFlex, navData.getFacilityInfo(), Integer.valueOf(numOfSelectedGuests), null, 8, null) : null, navData.getOrionFlex() != null ? String.valueOf(this.productStringHelper.getFlexEvents(navData.getOrionFlex())) : null, changeDetail).build());
    }
}

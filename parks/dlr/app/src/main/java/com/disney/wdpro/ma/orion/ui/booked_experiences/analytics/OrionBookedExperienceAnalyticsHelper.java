package com.disney.wdpro.ma.orion.ui.booked_experiences.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.maps.OrionBookedExperienceCardPressedContextMap;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.maps.OrionBookedExperienceHalfStackDismissedContextMap;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.maps.OrionBookedExperienceHalfStackItemPressedContextMap;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexBookingCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.FlexModifyPlanCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.IndividualLightningLanePurchaseCTAData;
import com.disney.wdpro.ma.orion.ui.booked_experiences.config.VirtualQueueDetailCTAData;
import com.disney.wdpro.ma.orion.ui.common.analytics.AnalyticsViewType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsConstants;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.extensions.MAAnalyticsDurationExtensions;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BA\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016Ju\u0010*\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u0017¢\u0006\u0004\b*\u0010+Ju\u0010/\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0017¢\u0006\u0004\b/\u00100J]\u00103\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u00102\u001a\u0002012\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010)\u001a\u00020\u0017¢\u0006\u0004\b3\u00104J\u0015\u00107\u001a\u00020\u00142\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u001d\u0010<\u001a\u00020\u00142\u0006\u00106\u001a\u0002092\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\u00142\u0006\u00106\u001a\u00020>2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b?\u0010@J\u001d\u0010B\u001a\u00020\u00142\u0006\u00106\u001a\u00020A2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0014¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010FR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010HR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010IR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010JR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010KR\u0016\u0010L\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/support/analytics/extensions/MAAnalyticsDurationExtensions;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackProductStringHelper;", "productStringHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackSListHelper;", "orionExperienceSListHelper", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "orionStandbyTypeResolver", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "globalCtaAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackProductStringHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackSListHelper;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;)V", "Ljava/time/LocalDateTime;", "", "setPageLoadTime", "(Ljava/time/LocalDateTime;)V", "", "attractionName", "parkName", "Ljava/time/LocalTime;", "searchTime", "waitTime", "btnTitle", "oneSourceId", "", "isCurrentlyOffered", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "ea", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "partySize", MooPath.PATH_PLACE_ORDER, "suborder", "section", "trackActionBookedEAExperienceCardClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IIILjava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "flex", "moduleTitle", "trackActionBookedFlexExperienceCardClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;IIILjava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "trackActionBookedVQExperienceCardClick", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;IILjava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;", "ctaData", "trackActionFlexModsHalfStackCTA", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexModifyPlanCTAData;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackAnalyticsHelper;", "viewType", "trackActionFlexHalfStackCTA", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/FlexBookingCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;", "trackActionEAHalfStackCTA", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/IndividualLightningLanePurchaseCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;", "trackActionVQHalfStackCTA", "(Lcom/disney/wdpro/ma/orion/ui/booked_experiences/config/VirtualQueueDetailCTAData;Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackAnalyticsHelper;)V", "trackHalfStackDismissAction", "()V", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackProductStringHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceHalfStackSListHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "pageLoadTime", "Ljava/time/LocalDateTime;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBookedExperienceAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBookedExperienceAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/booked_experiences/analytics/OrionBookedExperienceAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,518:1\n1#2:519\n*E\n"})
public final class OrionBookedExperienceAnalyticsHelper extends OrionCommonAnalytics implements MAAnalyticsDurationExtensions {
    public static final int $stable = 8;

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private final OrionGlobalCtaAnalyticsHelper globalCtaAnalyticsHelper;

    @NotNull
    private final OrionBookedExperienceHalfStackSListHelper orionExperienceSListHelper;

    @NotNull
    private final OrionStandbyTypeResolver orionStandbyTypeResolver;

    @NotNull
    private LocalDateTime pageLoadTime;

    @NotNull
    private final OrionBookedExperienceHalfStackProductStringHelper productStringHelper;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionBookedExperienceHalfStackAnalyticsHelper.values().length];
            try {
                iArr[OrionBookedExperienceHalfStackAnalyticsHelper.GetDetails.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionBookedExperienceHalfStackAnalyticsHelper.ViewMyDay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionBookedExperienceHalfStackAnalyticsHelper.CancelPlan.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionBookedExperienceHalfStackAnalyticsHelper.JoinAnother.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrionBookedExperienceHalfStackAnalyticsHelper.Redeem.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionBookedExperienceAnalyticsHelper(@NotNull OrionBookedExperienceHalfStackProductStringHelper orionBookedExperienceHalfStackProductStringHelper, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionBookedExperienceHalfStackSListHelper orionBookedExperienceHalfStackSListHelper, @NotNull k kVar, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver, @NotNull OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper) {
        super(kVar);
        Intrinsics.checkNotNullParameter(orionBookedExperienceHalfStackProductStringHelper, "productStringHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(orionBookedExperienceHalfStackSListHelper, "orionExperienceSListHelper");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "orionStandbyTypeResolver");
        Intrinsics.checkNotNullParameter(orionGlobalCtaAnalyticsHelper, "globalCtaAnalyticsHelper");
        this.productStringHelper = orionBookedExperienceHalfStackProductStringHelper;
        this.time = xVar;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.orionExperienceSListHelper = orionBookedExperienceHalfStackSListHelper;
        this.orionStandbyTypeResolver = orionStandbyTypeResolver;
        this.globalCtaAnalyticsHelper = orionGlobalCtaAnalyticsHelper;
        this.pageLoadTime = TimeExtensionsKt.toLocalDateTime(xVar);
    }

    public final void setPageLoadTime(@NotNull LocalDateTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.pageLoadTime = time;
    }

    public final void trackActionBookedEAExperienceCardClick(@NotNull String attractionName, @NotNull String parkName, @NotNull LocalTime searchTime, @NotNull String waitTime, @NotNull String btnTitle, @NotNull String oneSourceId, boolean isCurrentlyOffered, @NotNull OrionExpeditedAccess ea, @NotNull OrionFacilityInfo facilityInfo, int partySize, int order, int suborder, @NotNull String section) {
        LocalDateTime localDateTimePlusMinutes;
        AnalyticsViewType analyticsViewType;
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(btnTitle, "btnTitle");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(ea, "ea");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(section, "section");
        String durationInMinutesFrom = getDurationInMinutesFrom(LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime), this.pageLoadTime);
        String str = "";
        if (waitTime.length() > 0) {
            str = waitTime + " Minutes";
        }
        if (waitTime.length() == 0) {
            localDateTimePlusMinutes = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
        } else {
            Long longOrNull = StringsKt.toLongOrNull(waitTime);
            if (longOrNull != null) {
                localDateTimePlusMinutes = TimeExtensionsKt.toLocalDateTime(this.time).plusMinutes(longOrNull.longValue());
            } else {
                localDateTimePlusMinutes = null;
            }
        }
        if (localDateTimePlusMinutes == null) {
            localDateTimePlusMinutes = TimeExtensionsKt.toLocalDateTime(this.time);
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimePlusMinutes, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        if (isCurrentlyOffered) {
            analyticsViewType = AnalyticsViewType.AVAILABLE;
        } else {
            if (isCurrentlyOffered) {
                throw new NoWhenBranchMatchedException();
            }
            analyticsViewType = AnalyticsViewType.UNAVAILABLE;
        }
        AnalyticsViewType analyticsViewType2 = analyticsViewType;
        MAAnalyticsSList eASList = this.orionExperienceSListHelper.getEASList(facilityInfo, order, suborder, section, searchTime, durationInMinutesFrom, partySize);
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str2 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str3 = searchTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String value = analyticsViewType2.getValue();
        String string = eASList.toString();
        String expeditedAccessProductString = this.productStringHelper.getExpeditedAccessProductString(ea, facilityInfo, partySize);
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_BOOKED_EXPERIENCE_CARD_CLICK, new OrionBookedExperienceCardPressedContextMap(attractionName, parkName, str2, searchWindowDays, str3, durationInMinutesFrom, str, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LINK_TYPE, oneSourceId, value, string, expeditedAccessProductString == null ? "" : expeditedAccessProductString, this.productStringHelper.getExpeditedAccessEvents(ea).toString()).build());
    }

    public final void trackActionBookedFlexExperienceCardClick(@NotNull String attractionName, @NotNull String parkName, @NotNull LocalTime searchTime, @NotNull String waitTime, @NotNull String oneSourceId, boolean isCurrentlyOffered, @NotNull OrionFlex flex, @NotNull OrionFacilityInfo facilityInfo, int partySize, int order, int suborder, @NotNull String section, @NotNull String moduleTitle) {
        String str;
        AnalyticsViewType analyticsViewType;
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(waitTime, "waitTime");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(moduleTitle, "moduleTitle");
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
        if (waitTime.length() > 0) {
            str = waitTime + " Minutes";
        } else {
            str = "";
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        if (isCurrentlyOffered) {
            analyticsViewType = AnalyticsViewType.AVAILABLE;
        } else {
            if (isCurrentlyOffered) {
                throw new NoWhenBranchMatchedException();
            }
            analyticsViewType = AnalyticsViewType.UNAVAILABLE;
        }
        OrionBookedExperienceHalfStackSListHelper orionBookedExperienceHalfStackSListHelper = this.orionExperienceSListHelper;
        LocalTime localTime = localDateTimeOf.toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
        MAAnalyticsSList flexList = orionBookedExperienceHalfStackSListHelper.getFlexList(order, suborder, section, localTime, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), facilityInfo, partySize, moduleTitle);
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str2 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str3 = searchTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_BOOKED_EXPERIENCE_CARD_CLICK, new OrionBookedExperienceCardPressedContextMap(attractionName, parkName, str2, searchWindowDays, str3, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), str, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LINK_TYPE, oneSourceId, analyticsViewType.getValue(), flexList.toString(), this.productStringHelper.getFlexProductString(flex, facilityInfo, partySize), this.productStringHelper.getFlexEvents().toString()).build());
    }

    public final void trackActionBookedVQExperienceCardClick(@NotNull OrionFacilityInfo facilityInfo, @NotNull String parkName, @NotNull String attractionName, @NotNull LocalTime searchTime, @NotNull String btnTitle, @NotNull String oneSourceId, @NotNull OrionVirtualQueue vq, int partySize, int order, @NotNull String section) {
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(btnTitle, "btnTitle");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(section, "section");
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        AnalyticsViewType analyticsViewType = AnalyticsViewType.VIRTUAL_QUEUE;
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), searchTime);
        if (localDateTimeOf == null) {
            localDateTimeOf = TimeExtensionsKt.toLocalDateTime(this.time);
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, localDate, 2, (Object) null);
        String vQProductString = this.productStringHelper.getVQProductString(vq, facilityInfo, partySize);
        String str = vQProductString == null ? "" : vQProductString;
        String string = this.productStringHelper.getVQEvents().toString();
        MAAnalyticsSList vQSList = this.orionExperienceSListHelper.getVQSList(vq, order, order, section, facilityInfo.getPreferenceStatus(), facilityInfo.getId(), partySize);
        String str2 = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String searchTime2 = mAAnalyticsSearchDataCreate$default.getSearchTime();
        String searchWindowDays2 = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String waitTime = vq.getWaitTime();
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_BOOKED_EXPERIENCE_CARD_CLICK, new OrionBookedExperienceHalfStackItemPressedContextMap(attractionName, parkName, str2, searchWindowDays, searchTime2, searchWindowDays2, waitTime == null ? "" : waitTime, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LINK_TYPE, oneSourceId, analyticsViewType.getValue(), "", vQSList.toString(), str, string).build());
    }

    public final void trackActionEAHalfStackCTA(@NotNull IndividualLightningLanePurchaseCTAData ctaData, @NotNull OrionBookedExperienceHalfStackAnalyticsHelper viewType) {
        String waitTime;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        String name = ctaData.getExperience().getName();
        String parkName = ctaData.getPark().getParkName();
        LocalTime availableTime = ctaData.getAvailableTime();
        OrionStandbyWait standbyWait = ctaData.getExperience().getStandbyWait();
        if (standbyWait == null || (waitTime = standbyWait.getWaitTime()) == null) {
            waitTime = "";
        }
        String id = ctaData.getFacilityInfo().getId();
        OrionExpeditedAccess ea = ctaData.getEa();
        OrionFacilityInfo facilityInfo = ctaData.getFacilityInfo();
        int size = ctaData.getPark().getOnboardedGuests().size();
        int currentExperienceIndex = ctaData.getCurrentExperienceIndex();
        int currentItemIndex = ctaData.getCurrentItemIndex();
        String section = ctaData.getSection();
        AnalyticsViewType analyticsViewType = AnalyticsViewType.AVAILABLE;
        String durationInMinutesFrom = getDurationInMinutesFrom(LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), availableTime), this.pageLoadTime);
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), availableTime);
        if (waitTime.length() > 0) {
            str = waitTime + " Minutes";
        } else {
            str = "";
        }
        String str3 = str;
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        int i = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
        if (i != 1) {
            str2 = i != 2 ? OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_PURCHASE_ANOTHER : OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_VIEW_MY_DAY;
        } else {
            str2 = OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_GET_DETAILS;
        }
        MAAnalyticsSList eASList = this.orionExperienceSListHelper.getEASList(facilityInfo, currentExperienceIndex, currentItemIndex, section, availableTime, durationInMinutesFrom, size);
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str4 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str5 = availableTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        String durationInMinutesFrom2 = getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime);
        String value = analyticsViewType.getValue();
        String string = eASList.toString();
        String expeditedAccessProductString = this.productStringHelper.getExpeditedAccessProductString(ea, facilityInfo, size);
        getAnalyticsHelper().b(str2, new OrionBookedExperienceHalfStackItemPressedContextMap(name, parkName, str4, searchWindowDays, str5, durationInMinutesFrom2, str3, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LINK_TYPE, id, value, "", string, expeditedAccessProductString != null ? expeditedAccessProductString : "", this.productStringHelper.getExpeditedAccessEvents(ea).toString()).build());
    }

    public final void trackActionFlexHalfStackCTA(@NotNull FlexBookingCTAData ctaData, @NotNull OrionBookedExperienceHalfStackAnalyticsHelper viewType) {
        String str;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        String experienceName = ctaData.getExperienceName();
        String parkName = ctaData.getPark().getParkName();
        LocalTime availableTime = ctaData.getAvailableTime();
        String displayEnrollmentStartTime = ctaData.getFlex().getDisplayEnrollmentStartTime();
        String str2 = "";
        if (displayEnrollmentStartTime == null) {
            displayEnrollmentStartTime = "";
        }
        String id = ctaData.getFacilityInfo().getId();
        OrionFlex flex = ctaData.getFlex();
        OrionFacilityInfo facilityInfo = ctaData.getFacilityInfo();
        int size = ctaData.getPark().getOnboardedGuests().size();
        int currentExperienceIndex = ctaData.getCurrentExperienceIndex();
        int currentItemIndex = ctaData.getCurrentItemIndex();
        String section = ctaData.getSection();
        AnalyticsViewType analyticsViewType = AnalyticsViewType.AVAILABLE;
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), availableTime);
        if (displayEnrollmentStartTime.length() > 0) {
            str2 = displayEnrollmentStartTime + " Minutes";
        }
        String str3 = str2;
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        int i = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
        if (i == 1) {
            str = OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_GET_DETAILS;
        } else if (i != 2) {
            str = i != 3 ? OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_BOOK_ANOTHER : OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_CANCEL_PLAN;
        } else {
            str = OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_VIEW_MY_DAY;
        }
        OrionBookedExperienceHalfStackSListHelper orionBookedExperienceHalfStackSListHelper = this.orionExperienceSListHelper;
        LocalTime localTime = localDateTimeOf.toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
        MAAnalyticsSList flexList = orionBookedExperienceHalfStackSListHelper.getFlexList(currentExperienceIndex, currentItemIndex, section, localTime, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), facilityInfo, size, ctaData.getModuleTitle());
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str4 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str5 = availableTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        getAnalyticsHelper().b(str, new OrionBookedExperienceHalfStackItemPressedContextMap(experienceName, parkName, str4, searchWindowDays, str5, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), str3, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LINK_TYPE, id, analyticsViewType.getValue(), "", flexList.toString(), this.productStringHelper.getFlexProductString(flex, facilityInfo, size), this.productStringHelper.getFlexEvents().toString()).build());
    }

    public final void trackActionFlexModsHalfStackCTA(@NotNull FlexModifyPlanCTAData ctaData) {
        String str;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        String experienceName = ctaData.getExperienceName();
        String parkName = ctaData.getPark().getParkName();
        LocalTime availableTime = ctaData.getAvailableTime();
        String waitTime = ctaData.getWaitTime();
        String id = ctaData.getFacilityInfo().getId();
        OrionFlex flex = ctaData.getFlex();
        OrionFacilityInfo facilityInfo = ctaData.getFacilityInfo();
        int size = ctaData.getPark().getOnboardedGuests().size();
        int currentExperienceIndex = ctaData.getCurrentExperienceIndex();
        int currentItemIndex = ctaData.getCurrentItemIndex();
        String section = ctaData.getSection();
        AnalyticsViewType analyticsViewType = AnalyticsViewType.AVAILABLE;
        LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), availableTime);
        if (waitTime.length() > 0) {
            str = waitTime + " Minutes";
        } else {
            str = "";
        }
        String str2 = str;
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTimeOf, (LocalDateTime) null, TimeExtensionsKt.toLocalDate(this.time), 2, (Object) null);
        OrionBookedExperienceHalfStackSListHelper orionBookedExperienceHalfStackSListHelper = this.orionExperienceSListHelper;
        LocalTime localTime = localDateTimeOf.toLocalTime();
        Intrinsics.checkNotNullExpressionValue(localTime, "toLocalTime(...)");
        MAAnalyticsSList flexList = orionBookedExperienceHalfStackSListHelper.getFlexList(currentExperienceIndex, currentItemIndex, section, localTime, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), facilityInfo, size, ctaData.getModuleTitle());
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        DateTimeFormatterPatterns dateTimeFormatterPatterns = DateTimeFormatterPatterns.INSTANCE;
        String str3 = localDate.format(dateTimeFormatterPatterns.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        String searchWindowDays = mAAnalyticsSearchDataCreate$default.getSearchWindowDays();
        String str4 = availableTime.format(dateTimeFormatterPatterns.getAnalyticsHourMinsAMPMPattern());
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_MODIFY_PLAN, new OrionBookedExperienceHalfStackItemPressedContextMap(experienceName, parkName, str3, searchWindowDays, str4, getDurationInMinutesFrom(localDateTimeOf, this.pageLoadTime), str2, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LINK_TYPE, id, analyticsViewType.getValue(), "", flexList.toString(), this.productStringHelper.getFlexProductString(flex, facilityInfo, size), this.productStringHelper.getFlexEvents().toString()).build());
    }

    public final void trackActionVQHalfStackCTA(@NotNull VirtualQueueDetailCTAData ctaData, @NotNull OrionBookedExperienceHalfStackAnalyticsHelper viewType) {
        LocalDateTime localDateTime;
        String str;
        String waitTime;
        Intrinsics.checkNotNullParameter(ctaData, "ctaData");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        OrionFacilityInfo facilityInfo = ctaData.getFacilityInfo();
        String name = ctaData.getExperience().getName();
        String parkName = ctaData.getPark().getParkName();
        int size = ctaData.getPark().getOnboardedGuests().size();
        OrionVirtualQueue virtualQueue = ctaData.getExperience().getVirtualQueue();
        LocalTime availableTime = virtualQueue != null ? virtualQueue.getAvailableTime() : null;
        String id = ctaData.getFacilityInfo().getId();
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        OrionVirtualQueue virtualQueue2 = ctaData.getExperience().getVirtualQueue();
        int currentExperienceIndex = ctaData.getCurrentExperienceIndex();
        int currentExperienceIndex2 = ctaData.getCurrentExperienceIndex();
        AnalyticsViewType analyticsViewType = AnalyticsViewType.VIRTUAL_QUEUE;
        String section = ctaData.getSection();
        if (availableTime == null || (localDateTime = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), availableTime)) == null) {
            localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
        }
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate$default = MAAnalyticsSearchDataFactory.create$default(this.analyticsSearchDataFactory, localDateTime, (LocalDateTime) null, localDate, 2, (Object) null);
        int i = WhenMappings.$EnumSwitchMapping$0[viewType.ordinal()];
        if (i == 1) {
            str = OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_GET_DETAILS;
        } else if (i == 2) {
            str = OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_VIEW_MY_DAY;
        } else if (i != 4) {
            str = i != 5 ? OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LEAVE_QUEUE : OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_REDEEM;
        } else {
            str = OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_JOIN_ANOTHER;
        }
        String vQProductString = this.productStringHelper.getVQProductString(virtualQueue2, facilityInfo, size);
        String str2 = vQProductString == null ? "" : vQProductString;
        String string = this.productStringHelper.getVQEvents().toString();
        MAAnalyticsSList vQSList = virtualQueue2 != null ? this.orionExperienceSListHelper.getVQSList(virtualQueue2, currentExperienceIndex, currentExperienceIndex2, section, facilityInfo.getPreferenceStatus(), facilityInfo.getId(), size) : null;
        String str3 = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        getAnalyticsHelper().b(str, new OrionBookedExperienceHalfStackItemPressedContextMap(name, parkName, str3, mAAnalyticsSearchDataCreate$default.getSearchWindowDays(), mAAnalyticsSearchDataCreate$default.getSearchTime(), mAAnalyticsSearchDataCreate$default.getSearchWindowDays(), (virtualQueue2 == null || (waitTime = virtualQueue2.getWaitTime()) == null) ? "" : waitTime, OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_LINK_TYPE, id, analyticsViewType.getValue(), "", String.valueOf(vQSList), str2, string).build());
    }

    public final void trackHalfStackDismissAction() {
        getAnalyticsHelper().b(OrionExperienceAnalyticsConstants.VALUE_HALF_STACK_DISMISS, new OrionBookedExperienceHalfStackDismissedContextMap().build());
    }
}

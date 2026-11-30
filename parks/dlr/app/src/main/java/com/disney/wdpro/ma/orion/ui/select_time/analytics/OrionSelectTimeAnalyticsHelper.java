package com.disney.wdpro.ma.orion.ui.select_time.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.genie.OrionGenieOnboarding;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeChangePartyContextMap;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeContinueContextMap;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeIneligibleGuestsContextMap;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimePlansContextMap;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeSelectTimeFilterContextMap;
import com.disney.wdpro.ma.orion.ui.select_time.analytics.maps.OrionSelectTimeSoldOutStateContextMap;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016JM\u0010\u001a\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010!\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\u001fJ=\u0010&\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'JO\u00101\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/OrionSelectTimeAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orionGenieOnboarding", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;)V", "pageDetailName", "location", "", "searchPartySize", "", "searchResults", "parkId", "productId", "", "trackStateSelectTimeScreenLoad", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "searchTime", "searchWindow", "oneSourceId", "trackActionSelectTimeContinuePressed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "trackActionSelectTimeSelectTimeFilterPressed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionSelectTimePlansExpand", "(Ljava/lang/String;Ljava/lang/String;)V", "trackActionSelectTimePlansCollapse", "trackActionSelectTimeChangeParty", "numberOfUnits", "alertTitle", "alertMessage", "conflictMessage", "trackActionSelectTimeUserAlert", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parkName", "Ljava/time/LocalTime;", "Ljava/time/LocalDate;", "searchDate", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", MooPath.PATH_GUESTS, "trackStateSelectTimeSoldOut", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalTime;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/util/Set;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/genie/OrionGenieOnboarding;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectTimeAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final OrionGenieOnboarding orionGenieOnboarding;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionSelectTimeAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar, @NotNull x xVar, @NotNull OrionGenieOnboarding orionGenieOnboarding) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(orionGenieOnboarding, "orionGenieOnboarding");
        this.callingClass = str;
        this.time = xVar;
        this.orionGenieOnboarding = orionGenieOnboarding;
    }

    public final void trackActionSelectTimeChangeParty(@NotNull String searchTime, @NotNull String searchWindow) {
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionSelectTimeAnalyticsConstants.ACTION_SELECT_TIME_CHANGE_PARTY, new OrionSelectTimeChangePartyContextMap(str, searchTime, searchWindow, "Genie_Expedited_Access").build());
    }

    public final void trackActionSelectTimeContinuePressed(@NotNull String pageDetailName, @NotNull String location, @NotNull String searchTime, @NotNull String searchWindow, @NotNull String oneSourceId, int searchPartySize, @NotNull String parkId, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionSelectTimeAnalyticsConstants.ACTION_SELECT_TIME_CONTINUE, new OrionSelectTimeContinueContextMap(pageDetailName, location, "0", str, searchTime, searchWindow, oneSourceId, searchPartySize, getAnalyticsOnboardingStatus(this.orionGenieOnboarding.isParkOnboarded(parkId)), "Genie_Expedited_Access", productId).build());
    }

    public final void trackActionSelectTimePlansCollapse(@NotNull String searchTime, @NotNull String searchWindow) {
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionSelectTimeAnalyticsConstants.ACTION_SELECT_TIME_PLANS_COLLAPSE, new OrionSelectTimePlansContextMap(str, searchTime, searchWindow, "Genie_Expedited_Access").build());
    }

    public final void trackActionSelectTimePlansExpand(@NotNull String searchTime, @NotNull String searchWindow) {
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionSelectTimeAnalyticsConstants.ACTION_SELECT_TIME_PLANS_EXPAND, new OrionSelectTimePlansContextMap(str, searchTime, searchWindow, "Genie_Expedited_Access").build());
    }

    public final void trackActionSelectTimeSelectTimeFilterPressed(@NotNull String searchTime, @NotNull String searchWindow, @NotNull String searchResults, @NotNull String parkId) {
        Intrinsics.checkNotNullParameter(searchTime, "searchTime");
        Intrinsics.checkNotNullParameter(searchWindow, "searchWindow");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionSelectTimeAnalyticsConstants.ACTION_SELECT_TIME_TIME_FILTER_SELECTED, new OrionSelectTimeSelectTimeFilterContextMap(str, searchTime, searchWindow, searchResults, getAnalyticsOnboardingStatus(this.orionGenieOnboarding.isParkOnboarded(parkId)), "Genie_Expedited_Access").build());
    }

    public final void trackActionSelectTimeUserAlert(@NotNull String productId, int numberOfUnits, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull String conflictMessage, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        getAnalyticsHelper().b("User Alert", new OrionSelectTimeIneligibleGuestsContextMap(productId, numberOfUnits, alertTitle, alertMessage, conflictMessage, oneSourceId).build());
    }

    public final void trackStateSelectTimeScreenLoad(@NotNull String pageDetailName, @NotNull String location, int searchPartySize, @NotNull List<String> searchResults, @NotNull String parkId, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(searchResults, "searchResults");
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        String str = TimeExtensionsKt.toLocalDate(this.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(searchResults.size())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        getAnalyticsHelper().d(OrionSelectTimeAnalyticsConstants.VALUE_SELECT_TIME_SCREEN_LOAD_STATE, this.callingClass, new OrionSelectTimeScreenLoadContextMap(pageDetailName, location, "0", str, "Experience", searchPartySize, str2 + "|" + ListExtensionsKt.joinWithCommas(searchResults), getAnalyticsOnboardingStatus(this.orionGenieOnboarding.isParkOnboarded(parkId)), "Genie_Expedited_Access", productId).build());
    }

    public final void trackStateSelectTimeSoldOut(@NotNull String parkName, @NotNull String productId, @NotNull String alertMessage, @Nullable LocalTime searchTime, @NotNull LocalDate searchDate, @Nullable OrionFacilityInfo facilityInfo, @NotNull Set<OrionGuestModel> guests) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        getAnalyticsHelper().d(OrionSelectTimeAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new OrionSelectTimeSoldOutStateContextMap(parkName, productId, alertMessage, searchTime, searchDate, guests, facilityInfo).build());
    }
}

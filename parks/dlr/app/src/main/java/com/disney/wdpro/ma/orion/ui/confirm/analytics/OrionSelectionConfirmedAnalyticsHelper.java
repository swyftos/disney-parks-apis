package com.disney.wdpro.ma.orion.ui.confirm.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.confirm.analytics.maps.OrionSelectionConfirmedScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J_\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/analytics/OrionSelectionConfirmedAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "dataFactory", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/analytics/k;)V", "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_START_TIME, ServicesConstants.URL_PARAM_MENU_END_TIME, "getAnalyticsTimeString", "(Ljava/time/LocalTime;Ljava/time/LocalTime;)Ljava/lang/String;", "attractionName", "parkName", "", "isOnboarded", "Ljava/time/LocalDate;", "bookingDate", "confirmationNumber", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", MooPath.PATH_GUESTS, "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "", "trackStateConfirmationScreenLoad", "(Ljava/lang/String;Ljava/lang/String;ZLjava/time/LocalDate;Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)V", "trackActionViewMyDay", "()V", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectionConfirmedAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionConfirmedAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/confirm/analytics/OrionSelectionConfirmedAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
public final class OrionSelectionConfirmedAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final MAAnalyticsSearchDataFactory dataFactory;

    @NotNull
    private final x time;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionSelectionConfirmedAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "dataFactory");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
        this.time = xVar;
        this.dataFactory = mAAnalyticsSearchDataFactory;
    }

    private final String getAnalyticsTimeString(LocalTime startTime, LocalTime endTime) {
        DateTimeFormatter hourMinsAMPMPattern = DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        String str = startTime != null ? startTime.format(hourMinsAMPMPattern) : null;
        String str2 = endTime != null ? endTime.format(hourMinsAMPMPattern) : null;
        if (str == null || str.length() == 0) {
            return "";
        }
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + " - " + str2;
    }

    public final void trackActionViewMyDay() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "GeniePlusReserve");
        linkedHashMap.put("flow.name", "Genie_Plus_Reservation");
        getAnalyticsHelper().b("Confirmation_ViewMyDay", linkedHashMap);
    }

    public final void trackStateConfirmationScreenLoad(@NotNull String attractionName, @NotNull String parkName, boolean isOnboarded, @NotNull LocalDate bookingDate, @Nullable LocalTime startTime, @Nullable LocalTime endTime, @NotNull String confirmationNumber, @NotNull Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(bookingDate, "bookingDate");
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(isOnboarded);
        MAAnalyticsSearchData mAAnalyticsSearchDataCreate = this.dataFactory.create(startTime, endTime, bookingDate);
        String str = "0";
        String str2 = (startTime == null || (strValueOf = String.valueOf(Duration.between(TimeExtensionsKt.toLocalDateTime(this.time), LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), startTime)).toDays())) == null) ? "0" : strValueOf;
        if (startTime != null) {
            LocalDateTime localDateTime = TimeExtensionsKt.toLocalDateTime(this.time);
            LocalDateTime localDateTimeOf = LocalDateTime.of(TimeExtensionsKt.toLocalDate(this.time), startTime);
            Intrinsics.checkNotNullExpressionValue(localDateTimeOf, "of(...)");
            String searchWindow = getSearchWindow(localDateTime, localDateTimeOf);
            if (searchWindow != null) {
                str = searchWindow;
            }
        }
        getAnalyticsHelper().d(OrionSelectionConfirmedAnalyticsConstants.VALUE_SELECTION_CONFIRMED_PAGE_NAME, this.callingClass, new OrionSelectionConfirmedScreenLoadContextMap(attractionName, parkName, analyticsOnboardingStatus, guests, orionFacilityInfo, mAAnalyticsSearchDataCreate, str, confirmationNumber, getAnalyticsTimeString(startTime, endTime), str2, startTime).build());
    }
}

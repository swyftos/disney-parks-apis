package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Date;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\b\b\u0017\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\r2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;", "", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "category", "action", "", "createOlciCTAAnalyticsContext", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "createUnlockDoorCtaContext", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/analytics/k;", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CommonAnalyticsUtils {

    @NotNull
    public static final String BOOKING_WINDOW_KEY = "booking.window";

    @NotNull
    public static final String DIGITAL_KEY = "digitalKey";

    @NotNull
    public static final String LINK_CATEGORY = "link.category";

    @NotNull
    public static final String PAGE_DETAIL_NAME_KEY = "page.detailname";

    @NotNull
    private static final String PRODUCTS_KEY = "&&products";

    @NotNull
    public static final String SEARCH_DATE_KEY = "search.date";

    @NotNull
    public static final String SEARCH_WINDOW_KEY = "search.window";

    @NotNull
    private static final String SHOW_ROOM_DETAILS_ACTION = "ShowRoomDetails";

    @NotNull
    public static final String START_CHECK_IN_ACTION = "StartCheckIn";

    @NotNull
    public static final String S_LIST_ONE = "s.list1";

    @NotNull
    public static final String UNLOCK_DOOR_ACTION = "UnlockDoor";

    @NotNull
    public static final String UPDATE_CHECK_IN_ACTION = "UpdateCheckInAction";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Inject
    public CommonAnalyticsUtils(@NotNull DateTimeUtils dateTimeUtils, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.dateTimeUtils = dateTimeUtils;
        this.analyticsHelper = kVar;
    }

    @NotNull
    public Map<String, String> createOlciCTAAnalyticsContext(@Nullable ResortItem resortItem, @Nullable String category, @Nullable String action) {
        String name;
        String reservationNumber;
        String facilityId;
        long jDaysUntil = this.dateTimeUtils.daysUntil(resortItem != null ? resortItem.getStartDateTime() : null);
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        String str = "";
        mapR.put("link.category", category == null ? "" : category);
        if (resortItem == null || (name = resortItem.getName()) == null) {
            name = "";
        }
        mapR.put("page.detailName", name);
        if (Intrinsics.areEqual(START_CHECK_IN_ACTION, action)) {
            if (resortItem != null && (facilityId = resortItem.getFacilityId()) != null) {
                str = facilityId;
            }
            mapR.put("oneSourceId", str);
        } else if (Intrinsics.areEqual(UPDATE_CHECK_IN_ACTION, action)) {
            if (resortItem != null && (reservationNumber = resortItem.getReservationNumber()) != null) {
                str = reservationNumber;
            }
            mapR.put(PRODUCTS_KEY, str);
        }
        if ((resortItem != null ? resortItem.getStartDateTime() : null) != null && !Intrinsics.areEqual(SHOW_ROOM_DETAILS_ACTION, action) && !Intrinsics.areEqual(ResortCardManager.PAGE_MY_PLANS, category)) {
            mapR.put("booking.window", String.valueOf(jDaysUntil));
        }
        return mapR;
    }

    @Nullable
    public Map<String, String> createUnlockDoorCtaContext(@Nullable ResortItem resortItem, @Nullable String category) {
        String name;
        Date startDateTime;
        Map<String, String> mapR = this.analyticsHelper.r();
        if (resortItem != null) {
            name = resortItem.getName();
            startDateTime = resortItem.getStartDateTime();
        } else {
            name = null;
            startDateTime = null;
        }
        Intrinsics.checkNotNull(mapR);
        if (category == null) {
            category = "";
        }
        mapR.put("link.category", category);
        if (name != null && name.length() != 0) {
            if (name == null) {
                name = "";
            }
            mapR.put("page.detailname", name);
        }
        mapR.put("booking.window", String.valueOf(this.dateTimeUtils.getDifferenceInDays(new Date(), startDateTime)));
        mapR.put(S_LIST_ONE, DIGITAL_KEY);
        return mapR;
    }
}

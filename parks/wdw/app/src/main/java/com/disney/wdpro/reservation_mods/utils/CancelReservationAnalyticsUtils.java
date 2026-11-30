package com.disney.wdpro.reservation_mods.utils;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ+\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/reservation_mods/utils/CancelReservationAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "trackCancelReservationCTAButtonVisibility", "(Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "trackCancelReservationCTAButtonTap", "", "state", "", "contextData", "trackStateForWeb", "(Ljava/lang/String;Ljava/util/Map;)V", "action", "trackActionForWeb", "Lcom/disney/wdpro/analytics/k;", "Companion", "reservation-mods_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CancelReservationAnalyticsUtils {

    @NotNull
    private static final String CANCEL_ROOM_TRACK_ACTION = "CancelRoom";

    @NotNull
    private static final String CANCEL_ROOM_TRACK_TAP_ACTION = "CancelRoomTap";

    @NotNull
    private static final String CONFIRMATION_NUMBER_KEY = "confirmation";

    @NotNull
    private static final String DETAIL_NAME_KEY = "detail.name";

    @NotNull
    private static final String LINK_CATEGORY = "link.category";

    @NotNull
    private static final String PAGE_DETAIL_NAME_KEY = "page.detailname";

    @NotNull
    private static final String RESORT_DETAIL_LINK_CATEGORY = "ResortDetail";

    @NotNull
    private static final String S_LIST_ONE = "s.list1";

    @NotNull
    private final k analyticsHelper;

    @Inject
    public CancelReservationAnalyticsUtils(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    public final void trackActionForWeb(@Nullable String action, @NotNull Map<String, String> contextData) {
        Intrinsics.checkNotNullParameter(contextData, "contextData");
        this.analyticsHelper.b(action, contextData);
    }

    public final void trackCancelReservationCTAButtonTap(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY, RESORT_DETAIL_LINK_CATEGORY);
        mapR.put(S_LIST_ONE, CANCEL_ROOM_TRACK_ACTION);
        mapR.put(DETAIL_NAME_KEY, resortItem.getName());
        mapR.put(CONFIRMATION_NUMBER_KEY, resortItem.getConfirmationNumber());
        mapR.put(PAGE_DETAIL_NAME_KEY, resortItem.getName());
        this.analyticsHelper.b(CANCEL_ROOM_TRACK_TAP_ACTION, mapR);
    }

    public final void trackCancelReservationCTAButtonVisibility(@NotNull ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY, RESORT_DETAIL_LINK_CATEGORY);
        mapR.put(S_LIST_ONE, CANCEL_ROOM_TRACK_ACTION);
        mapR.put(CONFIRMATION_NUMBER_KEY, resortItem.getConfirmationNumber());
        mapR.put(PAGE_DETAIL_NAME_KEY, resortItem.getName());
        this.analyticsHelper.b(CANCEL_ROOM_TRACK_ACTION, mapR);
    }

    public final void trackStateForWeb(@Nullable String state, @NotNull Map<String, String> contextData) {
        Intrinsics.checkNotNullParameter(contextData, "contextData");
        this.analyticsHelper.d(state, "", contextData);
    }
}

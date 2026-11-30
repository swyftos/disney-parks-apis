package com.disney.wdpro.ma.orion.ui.confirm.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/confirm/analytics/OrionSelectionConfirmedAnalyticsConstants;", "", "<init>", "()V", "KEY_FLEX_RESERVATION", "", "KEY_FLEX_RES_UNITS", "KEY_BOOKING_MINUTE_WINDOWS", "KEY_CONFIRMATION", "VALUE_SELECTION_CONFIRMED_PAGE_NAME", "VALUE_SELECTION_CONFIRMED_VIEW_MY_DAY_ACTION", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectionConfirmedAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final OrionSelectionConfirmedAnalyticsConstants INSTANCE = new OrionSelectionConfirmedAnalyticsConstants();

    @NotNull
    public static final String KEY_BOOKING_MINUTE_WINDOWS = "booking.minuteswindow";

    @NotNull
    public static final String KEY_CONFIRMATION = "confirmation";

    @NotNull
    public static final String KEY_FLEX_RESERVATION = "flex.reservation";

    @NotNull
    public static final String KEY_FLEX_RES_UNITS = "flexres.units";

    @NotNull
    public static final String VALUE_SELECTION_CONFIRMED_PAGE_NAME = "tools/experience/genieplus/reserve/confirmation";

    @NotNull
    public static final String VALUE_SELECTION_CONFIRMED_VIEW_MY_DAY_ACTION = "Confirmation_ViewMyDay";

    private OrionSelectionConfirmedAnalyticsConstants() {
    }
}

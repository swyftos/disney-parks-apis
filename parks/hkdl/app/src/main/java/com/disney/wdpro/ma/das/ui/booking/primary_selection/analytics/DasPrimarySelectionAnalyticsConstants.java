package com.disney.wdpro.ma.das.ui.booking.primary_selection.analytics;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/analytics/DasPrimarySelectionAnalyticsConstants;", "", "<init>", "()V", "KEY_TOTAL_PARTY_SIZE", "", "ACTION_SELECT_PRIMARY", "ACTION_SELECT_PRIMARY_CONTINUE", "VALUE_PAGE_NAME", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPrimarySelectionAnalyticsConstants {
    public static final int $stable = 0;
    public static final String ACTION_SELECT_PRIMARY = "Select_Primary";
    public static final String ACTION_SELECT_PRIMARY_CONTINUE = "SelectPrimary_Continue";
    public static final DasPrimarySelectionAnalyticsConstants INSTANCE = new DasPrimarySelectionAnalyticsConstants();
    public static final String KEY_TOTAL_PARTY_SIZE = "total.partysize";
    public static final String VALUE_PAGE_NAME = "tools/das/selectprimary";

    private DasPrimarySelectionAnalyticsConstants() {
    }
}

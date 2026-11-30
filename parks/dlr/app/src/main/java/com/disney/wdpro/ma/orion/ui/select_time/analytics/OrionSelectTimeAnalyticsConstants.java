package com.disney.wdpro.ma.orion.ui.select_time.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/select_time/analytics/OrionSelectTimeAnalyticsConstants;", "", "<init>", "()V", "KEY_SEARCH_RESULTS", "", "ACTION_SELECT_TIME_CONTINUE", "ACTION_SELECT_TIME_TIME_FILTER_SELECTED", "ACTION_SELECT_TIME_PLANS_EXPAND", "ACTION_SELECT_TIME_PLANS_COLLAPSE", "ACTION_SELECT_TIME_CHANGE_PARTY", "VALUE_PAGE_NAME", "VALUE_SELECT_TIME_SCREEN_LOAD_STATE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionSelectTimeAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_SELECT_TIME_CHANGE_PARTY = "SelectTime_ChangeParty";

    @NotNull
    public static final String ACTION_SELECT_TIME_CONTINUE = "SelectTime_Continue";

    @NotNull
    public static final String ACTION_SELECT_TIME_PLANS_COLLAPSE = "SelectTime_PlansDuringThisTimeCollapse";

    @NotNull
    public static final String ACTION_SELECT_TIME_PLANS_EXPAND = "SelectTime_PlansDuringThisTimeExpand";

    @NotNull
    public static final String ACTION_SELECT_TIME_TIME_FILTER_SELECTED = "SelectTime_ViewTime";

    @NotNull
    public static final OrionSelectTimeAnalyticsConstants INSTANCE = new OrionSelectTimeAnalyticsConstants();

    @NotNull
    public static final String KEY_SEARCH_RESULTS = "search.results";

    @NotNull
    public static final String VALUE_PAGE_NAME = "commerce/experience/expeditedaccess/book/selecttime/soldout";

    @NotNull
    public static final String VALUE_SELECT_TIME_SCREEN_LOAD_STATE = "commerce/experience/expeditedaccess/book/selecttime";

    private OrionSelectTimeAnalyticsConstants() {
    }
}

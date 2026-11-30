package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectAnalyticsConstants;", "", "<init>", "()V", "VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY", "", "VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME", "VALUE_GENIE_PLUS_RESERVE_LINK_CATEGORY", "VALUE_GENIE_PLUS_RESERVATION_FLOW_NAME", "ACTION_GENIE_PLUS_PARK_SELECT_SCREEN", "ACTION_PARK_SELECT_SEE_EXPERIENCES", "ACTION_PARK_SELECT_SELECT_PRODUCT", "ACTION_PARK_SELECT_CONTINUE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusParkSelectAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_GENIE_PLUS_PARK_SELECT_SCREEN = "tools/experience/geniepluspurchase/dateparkselect";

    @NotNull
    public static final String ACTION_PARK_SELECT_CONTINUE = "DatePark_Continue";

    @NotNull
    public static final String ACTION_PARK_SELECT_SEE_EXPERIENCES = "DatePark_SeeExperiences";

    @NotNull
    public static final String ACTION_PARK_SELECT_SELECT_PRODUCT = "DatePark_SelectProduct";

    @NotNull
    public static final OrionGeniePlusParkSelectAnalyticsConstants INSTANCE = new OrionGeniePlusParkSelectAnalyticsConstants();

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME = "Genie_Plus_Purchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY = "GeniePlusPurchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_RESERVATION_FLOW_NAME = "Genie_Plus_Reservation";

    @NotNull
    public static final String VALUE_GENIE_PLUS_RESERVE_LINK_CATEGORY = "GeniePlusReserve";

    private OrionGeniePlusParkSelectAnalyticsConstants() {
    }
}

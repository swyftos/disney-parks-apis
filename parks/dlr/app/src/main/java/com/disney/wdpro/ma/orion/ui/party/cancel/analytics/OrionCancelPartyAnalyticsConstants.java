package com.disney.wdpro.ma.orion.ui.party.cancel.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsConstants;", "", "<init>", "()V", "KEY_PARTY_REMOVE", "", "VALUE_PAGE_NAME", "VALUE_MOD_TYPE_CANCEL_PARTY", "VALUE_GENIE_PLUS_RESERVE", "VALUE_GENIE_PLUS_RESERVATION", "ACTION_SELECT_ALL", "ACTION_DESELECT_ALL", "ACTION_SELECT_GUEST", "ACTION_DESELECT_GUEST", "ACTION_CONTINUE", "EVENT_274_COUNTER", "EVENT_275_NUM_OF_SELECTED_GUESTS", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCancelPartyAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_CONTINUE = "CancelSelection_Continue";

    @NotNull
    public static final String ACTION_DESELECT_ALL = "CancelSelection_DeselectAll";

    @NotNull
    public static final String ACTION_DESELECT_GUEST = "ConfirmParty_DeselectGuest";

    @NotNull
    public static final String ACTION_SELECT_ALL = "CancelSelection_SelectAll";

    @NotNull
    public static final String ACTION_SELECT_GUEST = "ConfirmParty_SelectGuest";

    @NotNull
    public static final String EVENT_274_COUNTER = "event274";

    @NotNull
    public static final String EVENT_275_NUM_OF_SELECTED_GUESTS = "event275";

    @NotNull
    public static final OrionCancelPartyAnalyticsConstants INSTANCE = new OrionCancelPartyAnalyticsConstants();

    @NotNull
    public static final String KEY_PARTY_REMOVE = "party.remove";

    @NotNull
    public static final String VALUE_GENIE_PLUS_RESERVATION = "Genie_Plus_Reservation";

    @NotNull
    public static final String VALUE_GENIE_PLUS_RESERVE = "GeniePlusReserve";

    @NotNull
    public static final String VALUE_MOD_TYPE_CANCEL_PARTY = "Chg:Cancel";

    @NotNull
    public static final String VALUE_PAGE_NAME = "tools/experience/genieplus/reserve/cancelselections";

    private OrionCancelPartyAnalyticsConstants() {
    }
}

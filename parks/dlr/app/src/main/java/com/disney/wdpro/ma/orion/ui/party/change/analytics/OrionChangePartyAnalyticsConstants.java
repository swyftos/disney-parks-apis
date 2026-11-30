package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyAnalyticsConstants;", "", "<init>", "()V", "VALUE_MOD_TYPE_CHG_PARTY", "", "VALUE_GENIE_PLUS_PURCHASE_PAGE_NAME", "VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY", "VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME", "VALUE_GENIE_PLUS_PURCHASE_PAGE_DETAILNAME", "VALUE_GENIE_PLUS_RESERVATION_PAGE_NAME", "VALUE_GENIE_PLUS_RESERVE_LINK_CATEGORY", "VALUE_GENIE_PLUS_RESERVATION_FLOW_NAME", "ACTION_CONFIRM_PARTY", "ACTION_SELECT_ALL", "ACTION_DESELECT_ALL", "ACTION_SELECT_GUEST", "ACTION_DESELECT_GUEST", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionChangePartyAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_CONFIRM_PARTY = "ConfirmParty_Confirm";

    @NotNull
    public static final String ACTION_DESELECT_ALL = "ConfirmParty_DeselectAll";

    @NotNull
    public static final String ACTION_DESELECT_GUEST = "SelectParty_RemoveGuest";

    @NotNull
    public static final String ACTION_SELECT_ALL = "ConfirmParty_SelectAll";

    @NotNull
    public static final String ACTION_SELECT_GUEST = "SelectParty_AddGuest";

    @NotNull
    public static final OrionChangePartyAnalyticsConstants INSTANCE = new OrionChangePartyAnalyticsConstants();

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_FLOW_NAME = "Genie_Plus_Purchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_LINK_CATEGORY = "GeniePlusPurchase";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_PAGE_DETAILNAME = "Genie Plus";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_PAGE_NAME = "commerce/experience/geniepluspurchase/confirmyourparty";

    @NotNull
    public static final String VALUE_GENIE_PLUS_RESERVATION_FLOW_NAME = "Genie_Plus_Reservation";

    @NotNull
    public static final String VALUE_GENIE_PLUS_RESERVATION_PAGE_NAME = "tools/experience/genieplus/reserve/confirmyourparty";

    @NotNull
    public static final String VALUE_GENIE_PLUS_RESERVE_LINK_CATEGORY = "GeniePlusReserve";

    @NotNull
    public static final String VALUE_MOD_TYPE_CHG_PARTY = "Chg:NumGuests";

    private OrionChangePartyAnalyticsConstants() {
    }
}

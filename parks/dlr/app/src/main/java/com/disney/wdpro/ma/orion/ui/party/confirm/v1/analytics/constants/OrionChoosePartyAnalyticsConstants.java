package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.constants;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/constants/OrionChoosePartyAnalyticsConstants;", "", "<init>", "()V", "VALUE_EA_SELECT_PARTY_PAGE_NAME", "", "VALUE_FLEX_SELECT_PARTY_PAGE_NAME", "VALUE_GENIE_PLUS_PURCHASE_SELECT_PARTY_PAGE_NAME", "ACTION_SELECT_ALL", "ACTION_DESELECT_ALL", "ACTION_ADD_GUEST", "ACTION_REMOVE_GUEST", "ACTION_CONTINUE", "ACTION_PURCHASE_GENIE_PLUS", "VALUE_PAGE_NAME", "VALUE_ALERT_MESSAGE", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionChoosePartyAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String ACTION_ADD_GUEST = "CreateParty_AddGuest";

    @NotNull
    public static final String ACTION_CONTINUE = "CreateParty_Continue";

    @NotNull
    public static final String ACTION_DESELECT_ALL = "CreateParty_DeSelectAll";

    @NotNull
    public static final String ACTION_PURCHASE_GENIE_PLUS = "ConfirmParty_PurchaseDisneyGeniePlus";

    @NotNull
    public static final String ACTION_REMOVE_GUEST = "CreateParty_RemoveGuest";

    @NotNull
    public static final String ACTION_SELECT_ALL = "CreateParty_SelectAll";

    @NotNull
    public static final OrionChoosePartyAnalyticsConstants INSTANCE = new OrionChoosePartyAnalyticsConstants();

    @NotNull
    public static final String VALUE_ALERT_MESSAGE = "Gate:1";

    @NotNull
    public static final String VALUE_EA_SELECT_PARTY_PAGE_NAME = "commerce/experience/expeditedaccess/book/selectparty";

    @NotNull
    public static final String VALUE_FLEX_SELECT_PARTY_PAGE_NAME = "tools/experience/genieplus/reserve/confirmyourparty";

    @NotNull
    public static final String VALUE_GENIE_PLUS_PURCHASE_SELECT_PARTY_PAGE_NAME = "commerce/experience/geniepluspurchase/confirmyourparty";

    @NotNull
    public static final String VALUE_PAGE_NAME = "commerce/experience/expeditedaccess/book/nsf_gate";

    private OrionChoosePartyAnalyticsConstants() {
    }
}

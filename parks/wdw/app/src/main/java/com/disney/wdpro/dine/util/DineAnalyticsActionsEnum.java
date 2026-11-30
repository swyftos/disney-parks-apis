package com.disney.wdpro.dine.util;

import com.disney.wdpro.base_sales_ui_lib.analytics.AnalyticsConstants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/dine/util/DineAnalyticsActionsEnum;", "", CheckoutConstants.ANALYTICS_COMMERCE_ACTION_KEY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "ACTION_USER_ALERT", "ACTION_CLICK_TO_CALL", "ACTION_CANCEL_TERMINATE", "ACTION_CANCEL_CONFIRM", "ACTION_MODIFY_RESERVATION", "ACTION_DETAIL_VIEW_CANCEL", "ACTION_DETAIL_VIEW_MODIFY", "ACTION_DETAIL_VIEW_MAP_VIEW", "ACTION_DETAIL_VIEW_MENU", "ACTION_DETAIL_VIEW_DINING_PARTY", "ACTION_MODIFY_SPECIAL_REQUEST", "ACTION_GUEST_POLICIES", "ACTION_MODIFY_SAVE_CHANGES", "ACTION_DINING_ADD_DRAWER_OPEN", "ACTION_DINING_ADD_DRAWER_LINK_RES", "ACTION_DINING_ADD_DRAWER_MAKE_RES", "ACTION_DINING_ADD_DRAWER_CLOSE", "ACTION_LOAD_TIME_LANDING", "ACTION_LOAD_TIME_CANCEL", "ACTION_MENU_TYPE", "ACTION_RETURN_LEVEL", "ACTION_MODIFY_LOCDETS_FIND_ON_MAP", "ACTION_MODIFY_LOCDETS_VIEW_MENU", "ACTION_MODIFY_LOCDETS_FIND_TABLE", "ACTION_LOAD_TIME_MODIFY", "ACTION_FIND_ON_MAP_CLOSE", "ACTION_PULL_REFRESH", "ACTION_RESERVATION_CARD_TAP", "ACTION_SAVE_GUEST", "ACTION_SAVE_PARTY", "ACTION_CONFIRM_EXPERIENCE_CHANGE", "ACTION_ORDER_CAKE", "ACTION_CAKE_CALL_TO_ORDER", "ACTION_CAKE_LEARN_MORE", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum DineAnalyticsActionsEnum {
    ACTION_USER_ALERT(AnalyticsConstants.ERROR_DIALOG_TRACK_ACTION),
    ACTION_CLICK_TO_CALL("Click to Call"),
    ACTION_CANCEL_TERMINATE("DineDetail_Cancel_Terminate"),
    ACTION_CANCEL_CONFIRM("DineDetail_Cancel_Confirm"),
    ACTION_MODIFY_RESERVATION("ModifyRes"),
    ACTION_DETAIL_VIEW_CANCEL("DineDetail_Cancel"),
    ACTION_DETAIL_VIEW_MODIFY("DineDetail_Modify"),
    ACTION_DETAIL_VIEW_MAP_VIEW("MapView"),
    ACTION_DETAIL_VIEW_MENU("ViewMenu"),
    ACTION_DETAIL_VIEW_DINING_PARTY("SelectParty"),
    ACTION_MODIFY_SPECIAL_REQUEST("Modify_SpecialRequest"),
    ACTION_GUEST_POLICIES("Modify_GuestPolicies"),
    ACTION_MODIFY_SAVE_CHANGES("Modify_SaveChanges"),
    ACTION_DINING_ADD_DRAWER_OPEN("Dining_AddDrawer_Open"),
    ACTION_DINING_ADD_DRAWER_LINK_RES("Dining_AddDrawer_LinkRes"),
    ACTION_DINING_ADD_DRAWER_MAKE_RES("Dining_AddDrawer_MakeRes"),
    ACTION_DINING_ADD_DRAWER_CLOSE("Dining_AddDrawer_Close"),
    ACTION_LOAD_TIME_LANDING("LoadTime_Landing"),
    ACTION_LOAD_TIME_CANCEL("LoadTime_DiningReservationsCancel"),
    ACTION_MENU_TYPE("DineDetail_%sMenu"),
    ACTION_RETURN_LEVEL("ReturnLevel_SwipeDown"),
    ACTION_MODIFY_LOCDETS_FIND_ON_MAP("Modify_LocDets_FindonMap"),
    ACTION_MODIFY_LOCDETS_VIEW_MENU("Modify_LocDets_ViewMenu"),
    ACTION_MODIFY_LOCDETS_FIND_TABLE("Modify_LocDets_FindTable"),
    ACTION_LOAD_TIME_MODIFY("LoadTime_Modify"),
    ACTION_FIND_ON_MAP_CLOSE("FindonMap_Close"),
    ACTION_PULL_REFRESH("pull.refresh"),
    ACTION_RESERVATION_CARD_TAP("Reservation Card Tap"),
    ACTION_SAVE_GUEST("SaveGuest"),
    ACTION_SAVE_PARTY("SaveParty"),
    ACTION_CONFIRM_EXPERIENCE_CHANGE("ConfirmExperienceChange"),
    ACTION_ORDER_CAKE("OrderCake"),
    ACTION_CAKE_CALL_TO_ORDER("CallToOrder"),
    ACTION_CAKE_LEARN_MORE(TicketSalesAnalyticsConstants.TICKET_SALES_ACTION_LEARN_MORE);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String action;

    DineAnalyticsActionsEnum(String str) {
        this.action = str;
    }

    @NotNull
    public static EnumEntries<DineAnalyticsActionsEnum> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }
}

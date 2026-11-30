package com.disney.wdpro.apcommerce.util.mocks;

import com.disney.wdpro.apcommerce.ui.model.Guest;
import com.disney.wdpro.apcommerce.ui.model.SelectableGuestItem;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class MockUpgradeGuestSelectionTicket {
    public static List<SelectableGuestItem> mockOtherTickets() {
        ArrayList arrayListI = n1.i();
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Calborah", "Hopps").build(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT, null, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT).setChecked(false).setEnabled(false).setValueApplied("$105 value applied").build());
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Khurshid", "Jeffrey").build(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT, null, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT).setChecked(false).setEnabled(false).setValueApplied("$105 value applied").build());
        return arrayListI;
    }

    public static List<SelectableGuestItem> mockSelected(String str) {
        ArrayList arrayListI = n1.i();
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Judy", "Hopps").build(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT, str, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT).setChecked(true).setEnabled(true).setValueApplied("$105 value applied").build());
        return arrayListI;
    }

    public static List<SelectableGuestItem> mockUnselected() {
        ArrayList arrayListI = n1.i();
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Jill", "Hopps").build(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT, null, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT).setChecked(false).setEnabled(true).setValueApplied("$105 value applied").build());
        arrayListI.add(new SelectableGuestItem.Builder(new Guest.Builder("Donnell", "Wo").build(), TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT, null, TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT).setChecked(false).setEnabled(true).setValueApplied("$105 value applied").build());
        return arrayListI;
    }
}

package com.disney.wdpro.base_sales_ui_lib.manager;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticket_sales_booking_lib.business.product.assemblerapi.model.DscribeResponse;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface TicketSalesAboutFragmentDataManager extends CacheContextModifier<TicketSalesAboutFragmentDataManager> {

    public static class ImportantOneDayTicketDetailsEvent extends t<DscribeResponse> {
    }

    @UIEvent
    ImportantOneDayTicketDetailsEvent fetchImportantOneDayTicketDetails();
}

package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.utils.AdobeTargetUtils;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes34.dex */
public final class TicketSalesUIModule_GetAdobeTargetUtilsFactory implements e<AdobeTargetUtils> {
    private final TicketSalesUIModule module;

    private TicketSalesUIModule_GetAdobeTargetUtilsFactory(TicketSalesUIModule ticketSalesUIModule) {
        this.module = ticketSalesUIModule;
    }

    public static TicketSalesUIModule_GetAdobeTargetUtilsFactory create(TicketSalesUIModule ticketSalesUIModule) {
        return new TicketSalesUIModule_GetAdobeTargetUtilsFactory(ticketSalesUIModule);
    }

    public static AdobeTargetUtils getAdobeTargetUtils(TicketSalesUIModule ticketSalesUIModule) {
        return (AdobeTargetUtils) i.e(ticketSalesUIModule.getAdobeTargetUtils());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdobeTargetUtils m3get() {
        return getAdobeTargetUtils(this.module);
    }
}

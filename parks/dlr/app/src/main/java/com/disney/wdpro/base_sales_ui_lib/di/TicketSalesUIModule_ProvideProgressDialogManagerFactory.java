package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.fragments.ProgressDialogFragment;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesUIModule_ProvideProgressDialogManagerFactory implements e<ProgressDialogFragment.ProgressDialogManager> {
    private final TicketSalesUIModule module;

    private TicketSalesUIModule_ProvideProgressDialogManagerFactory(TicketSalesUIModule ticketSalesUIModule) {
        this.module = ticketSalesUIModule;
    }

    public static TicketSalesUIModule_ProvideProgressDialogManagerFactory create(TicketSalesUIModule ticketSalesUIModule) {
        return new TicketSalesUIModule_ProvideProgressDialogManagerFactory(ticketSalesUIModule);
    }

    public static ProgressDialogFragment.ProgressDialogManager provideProgressDialogManager(TicketSalesUIModule ticketSalesUIModule) {
        return (ProgressDialogFragment.ProgressDialogManager) i.e(ticketSalesUIModule.provideProgressDialogManager());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProgressDialogFragment.ProgressDialogManager m237get() {
        return provideProgressDialogManager(this.module);
    }
}

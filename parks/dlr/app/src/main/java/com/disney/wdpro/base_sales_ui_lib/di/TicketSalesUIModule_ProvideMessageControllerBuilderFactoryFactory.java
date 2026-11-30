package com.disney.wdpro.base_sales_ui_lib.di;

import com.disney.wdpro.base_sales_ui_lib.message_controller.MessageControllerBuilderFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesUIModule_ProvideMessageControllerBuilderFactoryFactory implements e<MessageControllerBuilderFactory> {
    private final TicketSalesUIModule module;

    private TicketSalesUIModule_ProvideMessageControllerBuilderFactoryFactory(TicketSalesUIModule ticketSalesUIModule) {
        this.module = ticketSalesUIModule;
    }

    public static TicketSalesUIModule_ProvideMessageControllerBuilderFactoryFactory create(TicketSalesUIModule ticketSalesUIModule) {
        return new TicketSalesUIModule_ProvideMessageControllerBuilderFactoryFactory(ticketSalesUIModule);
    }

    public static MessageControllerBuilderFactory provideMessageControllerBuilderFactory(TicketSalesUIModule ticketSalesUIModule) {
        return (MessageControllerBuilderFactory) i.e(ticketSalesUIModule.provideMessageControllerBuilderFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MessageControllerBuilderFactory m235get() {
        return provideMessageControllerBuilderFactory(this.module);
    }
}

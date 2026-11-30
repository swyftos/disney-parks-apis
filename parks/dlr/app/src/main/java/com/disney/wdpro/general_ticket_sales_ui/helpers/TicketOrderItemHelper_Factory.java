package com.disney.wdpro.general_ticket_sales_ui.helpers;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class TicketOrderItemHelper_Factory implements e<TicketOrderItemHelper> {

    private static final class InstanceHolder {
        static final TicketOrderItemHelper_Factory INSTANCE = new TicketOrderItemHelper_Factory();

        private InstanceHolder() {
        }
    }

    public static TicketOrderItemHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TicketOrderItemHelper newInstance() {
        return new TicketOrderItemHelper();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketOrderItemHelper m21get() {
        return newInstance();
    }
}

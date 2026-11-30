package com.disney.wdpro.ticketcommerce.mvp.presenters;

import com.disney.wdpro.ticketcommerce.mvp.views.BaseView;
import com.squareup.otto.Bus;

/* JADX INFO: loaded from: classes28.dex */
public class TicketCommercePresenter<BV extends BaseView> extends BasePresenter<BV> {
    protected TicketCommercePresenter(Bus bus) {
        super(bus);
    }
}

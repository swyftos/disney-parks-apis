package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.a0;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public final class TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory implements e<a0> {
    private final j<Context> contextProvider;
    private final TicketSalesHybridUIModule module;

    private TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory(TicketSalesHybridUIModule ticketSalesHybridUIModule, j<Context> jVar) {
        this.module = ticketSalesHybridUIModule;
        this.contextProvider = jVar;
    }

    public static TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory create(TicketSalesHybridUIModule ticketSalesHybridUIModule, j<Context> jVar) {
        return new TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory(ticketSalesHybridUIModule, jVar);
    }

    public static a0 provideTicketSalesAndroidHybridDeepLinks(TicketSalesHybridUIModule ticketSalesHybridUIModule, Context context) {
        return (a0) i.e(ticketSalesHybridUIModule.provideTicketSalesAndroidHybridDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m42get() {
        return provideTicketSalesAndroidHybridDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}

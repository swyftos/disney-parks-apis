package com.disney.wdpro.commerce_hybrid_ui.ticket_sales.di;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes35.dex */
public final class TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory implements e<c0> {
    private final j<Context> contextProvider;
    private final TicketSalesHybridUIModule module;

    private TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory(TicketSalesHybridUIModule ticketSalesHybridUIModule, j<Context> jVar) {
        this.module = ticketSalesHybridUIModule;
        this.contextProvider = jVar;
    }

    public static TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory create(TicketSalesHybridUIModule ticketSalesHybridUIModule, j<Context> jVar) {
        return new TicketSalesHybridUIModule_ProvideTicketSalesAndroidHybridDeepLinksFactory(ticketSalesHybridUIModule, jVar);
    }

    public static c0 provideTicketSalesAndroidHybridDeepLinks(TicketSalesHybridUIModule ticketSalesHybridUIModule, Context context) {
        return (c0) i.e(ticketSalesHybridUIModule.provideTicketSalesAndroidHybridDeepLinks(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c0 m31get() {
        return provideTicketSalesAndroidHybridDeepLinks(this.module, (Context) this.contextProvider.get());
    }
}

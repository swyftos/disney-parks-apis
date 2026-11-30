package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ticketcommerce.TicketCommerceConfiguration;

/* JADX INFO: loaded from: classes32.dex */
public final class z implements jm0.e<TicketCommerceConfiguration> {
    private final jm0.j<w.a> commerceConfigurationProvider;
    private final w module;

    private z(w wVar, jm0.j<w.a> jVar) {
        this.module = wVar;
        this.commerceConfigurationProvider = jVar;
    }

    public static z a(w wVar, jm0.j<w.a> jVar) {
        return new z(wVar, jVar);
    }

    public static TicketCommerceConfiguration c(w wVar, Object obj) {
        return (TicketCommerceConfiguration) jm0.i.e(wVar.c((w.a) obj));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TicketCommerceConfiguration get() {
        return c(this.module, this.commerceConfigurationProvider.get());
    }
}

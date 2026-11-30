package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketcommerce.ui.managers.ParkHoursScheduleRepository;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideParkHoursScheduleRepositoryFactory implements e<ParkHoursScheduleRepository> {
    private final j<w> databaseProvider;
    private final TicketCommerceUIModule module;
    private final j<x> timeProvider;

    private TicketCommerceUIModule_ProvideParkHoursScheduleRepositoryFactory(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar, j<x> jVar2) {
        this.module = ticketCommerceUIModule;
        this.databaseProvider = jVar;
        this.timeProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideParkHoursScheduleRepositoryFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<w> jVar, j<x> jVar2) {
        return new TicketCommerceUIModule_ProvideParkHoursScheduleRepositoryFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static ParkHoursScheduleRepository provideParkHoursScheduleRepository(TicketCommerceUIModule ticketCommerceUIModule, w wVar, x xVar) {
        return (ParkHoursScheduleRepository) i.e(ticketCommerceUIModule.provideParkHoursScheduleRepository(wVar, xVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkHoursScheduleRepository m21get() {
        return provideParkHoursScheduleRepository(this.module, (w) this.databaseProvider.get(), (x) this.timeProvider.get());
    }
}

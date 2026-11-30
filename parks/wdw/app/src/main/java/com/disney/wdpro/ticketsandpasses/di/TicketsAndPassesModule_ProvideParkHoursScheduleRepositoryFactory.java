package com.disney.wdpro.ticketsandpasses.di;

import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.ticketsandpasses.ui.managers.ParkHoursScheduleRepository;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketsAndPassesModule_ProvideParkHoursScheduleRepositoryFactory implements jm0.e<ParkHoursScheduleRepository> {
    private final j<w> databaseProvider;
    private final TicketsAndPassesModule module;

    private TicketsAndPassesModule_ProvideParkHoursScheduleRepositoryFactory(TicketsAndPassesModule ticketsAndPassesModule, j<w> jVar) {
        this.module = ticketsAndPassesModule;
        this.databaseProvider = jVar;
    }

    public static TicketsAndPassesModule_ProvideParkHoursScheduleRepositoryFactory create(TicketsAndPassesModule ticketsAndPassesModule, j<w> jVar) {
        return new TicketsAndPassesModule_ProvideParkHoursScheduleRepositoryFactory(ticketsAndPassesModule, jVar);
    }

    public static ParkHoursScheduleRepository provideParkHoursScheduleRepository(TicketsAndPassesModule ticketsAndPassesModule, w wVar) {
        return (ParkHoursScheduleRepository) jm0.i.e(ticketsAndPassesModule.provideParkHoursScheduleRepository(wVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ParkHoursScheduleRepository m146get() {
        return provideParkHoursScheduleRepository(this.module, (w) this.databaseProvider.get());
    }
}

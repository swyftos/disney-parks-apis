package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class CalendarDataManagerImpl_Factory implements tk0.e<CalendarDataManagerImpl> {
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;
    private final j<x> timeProvider;

    private CalendarDataManagerImpl_Factory(j<x> jVar, j<TicketsAndPassesConfiguration> jVar2) {
        this.timeProvider = jVar;
        this.ticketsAndPassesConfigurationProvider = jVar2;
    }

    public static CalendarDataManagerImpl_Factory create(j<x> jVar, j<TicketsAndPassesConfiguration> jVar2) {
        return new CalendarDataManagerImpl_Factory(jVar, jVar2);
    }

    public static CalendarDataManagerImpl newInstance(x xVar) {
        return new CalendarDataManagerImpl(xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarDataManagerImpl m52get() {
        CalendarDataManagerImpl calendarDataManagerImplNewInstance = newInstance((x) this.timeProvider.get());
        CalendarDataManagerImpl_MembersInjector.injectTicketsAndPassesConfiguration(calendarDataManagerImplNewInstance, (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
        return calendarDataManagerImplNewInstance;
    }
}

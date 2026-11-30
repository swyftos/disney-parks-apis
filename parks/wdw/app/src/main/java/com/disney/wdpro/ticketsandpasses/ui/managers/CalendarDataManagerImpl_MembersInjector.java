package com.disney.wdpro.ticketsandpasses.ui.managers;

import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConfiguration;
import jm0.j;

/* JADX INFO: loaded from: classes29.dex */
public final class CalendarDataManagerImpl_MembersInjector implements im0.b<CalendarDataManagerImpl> {
    private final j<TicketsAndPassesConfiguration> ticketsAndPassesConfigurationProvider;

    private CalendarDataManagerImpl_MembersInjector(j<TicketsAndPassesConfiguration> jVar) {
        this.ticketsAndPassesConfigurationProvider = jVar;
    }

    public static im0.b<CalendarDataManagerImpl> create(j<TicketsAndPassesConfiguration> jVar) {
        return new CalendarDataManagerImpl_MembersInjector(jVar);
    }

    public static void injectTicketsAndPassesConfiguration(CalendarDataManagerImpl calendarDataManagerImpl, TicketsAndPassesConfiguration ticketsAndPassesConfiguration) {
        calendarDataManagerImpl.ticketsAndPassesConfiguration = ticketsAndPassesConfiguration;
    }

    public void injectMembers(CalendarDataManagerImpl calendarDataManagerImpl) {
        injectTicketsAndPassesConfiguration(calendarDataManagerImpl, (TicketsAndPassesConfiguration) this.ticketsAndPassesConfigurationProvider.get());
    }
}

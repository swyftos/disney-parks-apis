package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCalendarDelegateFactory implements e<CalendarDelegate> {
    private final j<a> appVersionUtilsProvider;
    private final j<CalendarInteractor> calendarInteractorProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final TicketCommerceUIModule module;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final j<x> timeProvider;

    private TicketCommerceUIModule_ProvideCalendarDelegateFactory(TicketCommerceUIModule ticketCommerceUIModule, j<CalendarInteractor> jVar, j<TicketCommerceResourceProvider> jVar2, j<x> jVar3, j<CouchbaseResourceManager> jVar4, j<RemoteConfiguration> jVar5, j<a> jVar6) {
        this.module = ticketCommerceUIModule;
        this.calendarInteractorProvider = jVar;
        this.ticketCommerceResourceProvider = jVar2;
        this.timeProvider = jVar3;
        this.couchbaseResourceManagerProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
    }

    public static TicketCommerceUIModule_ProvideCalendarDelegateFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<CalendarInteractor> jVar, j<TicketCommerceResourceProvider> jVar2, j<x> jVar3, j<CouchbaseResourceManager> jVar4, j<RemoteConfiguration> jVar5, j<a> jVar6) {
        return new TicketCommerceUIModule_ProvideCalendarDelegateFactory(ticketCommerceUIModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static CalendarDelegate provideCalendarDelegate(TicketCommerceUIModule ticketCommerceUIModule, CalendarInteractor calendarInteractor, TicketCommerceResourceProvider ticketCommerceResourceProvider, x xVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, a aVar) {
        return (CalendarDelegate) i.e(ticketCommerceUIModule.provideCalendarDelegate(calendarInteractor, ticketCommerceResourceProvider, xVar, couchbaseResourceManager, remoteConfiguration, aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarDelegate m0get() {
        return provideCalendarDelegate(this.module, (CalendarInteractor) this.calendarInteractorProvider.get(), (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get(), (x) this.timeProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}

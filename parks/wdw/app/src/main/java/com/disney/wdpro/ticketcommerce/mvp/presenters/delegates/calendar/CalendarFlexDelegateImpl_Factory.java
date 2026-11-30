package com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.util.provider.TicketCommerceResourceProvider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class CalendarFlexDelegateImpl_Factory implements e<CalendarFlexDelegateImpl> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<CalendarInteractor> calendarInteractorProvider;
    private final j<CouchbaseResourceManager> couchbaseResourceManagerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<TicketCommerceResourceProvider> ticketCommerceResourceProvider;
    private final j<x> timeProvider;

    private CalendarFlexDelegateImpl_Factory(j<CalendarInteractor> jVar, j<TicketCommerceResourceProvider> jVar2, j<x> jVar3, j<CouchbaseResourceManager> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6) {
        this.calendarInteractorProvider = jVar;
        this.ticketCommerceResourceProvider = jVar2;
        this.timeProvider = jVar3;
        this.couchbaseResourceManagerProvider = jVar4;
        this.remoteConfigurationProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
    }

    public static CalendarFlexDelegateImpl_Factory create(j<CalendarInteractor> jVar, j<TicketCommerceResourceProvider> jVar2, j<x> jVar3, j<CouchbaseResourceManager> jVar4, j<RemoteConfiguration> jVar5, j<com.disney.wdpro.commons.utils.a> jVar6) {
        return new CalendarFlexDelegateImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static CalendarFlexDelegateImpl newInstance(CalendarInteractor calendarInteractor, TicketCommerceResourceProvider ticketCommerceResourceProvider, x xVar, CouchbaseResourceManager couchbaseResourceManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new CalendarFlexDelegateImpl(calendarInteractor, ticketCommerceResourceProvider, xVar, couchbaseResourceManager, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarFlexDelegateImpl m75get() {
        return newInstance((CalendarInteractor) this.calendarInteractorProvider.get(), (TicketCommerceResourceProvider) this.ticketCommerceResourceProvider.get(), (x) this.timeProvider.get(), (CouchbaseResourceManager) this.couchbaseResourceManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}

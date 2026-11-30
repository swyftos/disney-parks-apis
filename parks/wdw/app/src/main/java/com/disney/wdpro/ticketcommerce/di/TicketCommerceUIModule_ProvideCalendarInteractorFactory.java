package com.disney.wdpro.ticketcommerce.di;

import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractor;
import com.disney.wdpro.ticketcommerce.mvp.interactors.CalendarInteractorImpl;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class TicketCommerceUIModule_ProvideCalendarInteractorFactory implements e<CalendarInteractor> {
    private final j<CalendarInteractorImpl> calendarInteractorProvider;
    private final TicketCommerceUIModule module;
    private final j<ProxyFactory> proxyFactoryProvider;

    private TicketCommerceUIModule_ProvideCalendarInteractorFactory(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<CalendarInteractorImpl> jVar2) {
        this.module = ticketCommerceUIModule;
        this.proxyFactoryProvider = jVar;
        this.calendarInteractorProvider = jVar2;
    }

    public static TicketCommerceUIModule_ProvideCalendarInteractorFactory create(TicketCommerceUIModule ticketCommerceUIModule, j<ProxyFactory> jVar, j<CalendarInteractorImpl> jVar2) {
        return new TicketCommerceUIModule_ProvideCalendarInteractorFactory(ticketCommerceUIModule, jVar, jVar2);
    }

    public static CalendarInteractor provideCalendarInteractor(TicketCommerceUIModule ticketCommerceUIModule, ProxyFactory proxyFactory, CalendarInteractorImpl calendarInteractorImpl) {
        return (CalendarInteractor) i.e(ticketCommerceUIModule.provideCalendarInteractor(proxyFactory, calendarInteractorImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CalendarInteractor m1get() {
        return provideCalendarInteractor(this.module, (ProxyFactory) this.proxyFactoryProvider.get(), (CalendarInteractorImpl) this.calendarInteractorProvider.get());
    }
}

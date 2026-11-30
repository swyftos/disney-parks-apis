package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateFactory;
import jm0.j;

/* JADX INFO: loaded from: classes28.dex */
public final class ResidentOfferConfigureTicketsInteractorImpl_Factory implements jm0.e<ResidentOfferConfigureTicketsInteractorImpl> {
    private final j<CalendarDelegateFactory> calendarDelegateFactoryProvider;
    private final j<TicketSalesInteractorImpl> ticketSalesInteractorProvider;

    private ResidentOfferConfigureTicketsInteractorImpl_Factory(j<TicketSalesInteractorImpl> jVar, j<CalendarDelegateFactory> jVar2) {
        this.ticketSalesInteractorProvider = jVar;
        this.calendarDelegateFactoryProvider = jVar2;
    }

    public static ResidentOfferConfigureTicketsInteractorImpl_Factory create(j<TicketSalesInteractorImpl> jVar, j<CalendarDelegateFactory> jVar2) {
        return new ResidentOfferConfigureTicketsInteractorImpl_Factory(jVar, jVar2);
    }

    public static ResidentOfferConfigureTicketsInteractorImpl newInstance(TicketSalesInteractorImpl ticketSalesInteractorImpl, CalendarDelegateFactory calendarDelegateFactory) {
        return new ResidentOfferConfigureTicketsInteractorImpl(ticketSalesInteractorImpl, calendarDelegateFactory);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResidentOfferConfigureTicketsInteractorImpl m40get() {
        return newInstance((TicketSalesInteractorImpl) this.ticketSalesInteractorProvider.get(), (CalendarDelegateFactory) this.calendarDelegateFactoryProvider.get());
    }
}

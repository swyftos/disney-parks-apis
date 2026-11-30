package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegate;
import com.disney.wdpro.ticketcommerce.mvp.presenters.delegates.calendar.CalendarDelegateFactory;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes28.dex */
public class ResidentOfferConfigureTicketsInteractorImpl implements ResidentOfferConfigureTicketsInteractor {
    private final CalendarDelegateFactory calendarDelegateFactory;
    private boolean showCalendar;
    private final TicketSalesInteractor ticketSalesInteractor;

    @Inject
    public ResidentOfferConfigureTicketsInteractorImpl(TicketSalesInteractorImpl ticketSalesInteractorImpl, CalendarDelegateFactory calendarDelegateFactory) {
        this.ticketSalesInteractor = ticketSalesInteractorImpl;
        this.calendarDelegateFactory = calendarDelegateFactory;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ResidentOfferConfigureTicketsInteractor
    public CalendarDelegate getCalendarDelegate(boolean z) {
        boolean z2 = !this.ticketSalesInteractor.isResidentOffersEnabled() || z;
        this.showCalendar = z2;
        return this.calendarDelegateFactory.getCalendarDelegate(z2);
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ResidentOfferConfigureTicketsInteractor
    public boolean isCalendarShown() {
        return this.showCalendar;
    }

    @Override // com.disney.wdpro.ticketcommerce.mvp.interactors.ResidentOfferConfigureTicketsInteractor
    public boolean isResidentOffersEnabled() {
        return this.ticketSalesInteractor.isResidentOffersEnabled();
    }
}

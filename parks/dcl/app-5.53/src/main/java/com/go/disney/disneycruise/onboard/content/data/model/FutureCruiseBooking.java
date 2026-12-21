package com.go.disney.disneycruise.onboard.content.data.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FutureCruiseBooking {
    private DepositPayment bookingDepositPayment;
    private BookingEmailScreen bookingEmailScreen;
    private BookingRoomsSelection bookingRoomsSelection;
    private BookingTravelAgent bookingTravelAgent;

    public BookingRoomsSelection getBookingRoomsSelection() {
        return this.bookingRoomsSelection;
    }

    public BookingEmailScreen getBookingEmailScreen() {
        return this.bookingEmailScreen;
    }

    public BookingTravelAgent getBookingTravelAgent() {
        return this.bookingTravelAgent;
    }

    public DepositPayment getBookingDepositPayment() {
        return this.bookingDepositPayment;
    }

    public void setBookingRoomsSelection(BookingRoomsSelection bookingRoomsSelection) {
        this.bookingRoomsSelection = bookingRoomsSelection;
    }

    public void setBookingEmailScreen(BookingEmailScreen bookingEmailScreen) {
        this.bookingEmailScreen = bookingEmailScreen;
    }

    public void setBookingTravelAgent(BookingTravelAgent bookingTravelAgent) {
        this.bookingTravelAgent = bookingTravelAgent;
    }

    public void setBookingDepositPayment(DepositPayment bookingDepositPayment) {
        this.bookingDepositPayment = bookingDepositPayment;
    }
}

package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class PlaceOrderError implements h0 {
    private String errorMessage;
    private List<Error> errors;

    public static class Error extends i0.a {
        private String bookingId;
        private String offerId;

        public String getBookingId() {
            return this.bookingId;
        }

        public String getOfferId() {
            return this.offerId;
        }
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public List<Error> getErrors() {
        return this.errors;
    }
}

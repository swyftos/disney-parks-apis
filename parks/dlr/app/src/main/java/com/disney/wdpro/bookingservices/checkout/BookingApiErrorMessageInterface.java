package com.disney.wdpro.bookingservices.checkout;

import com.disney.wdpro.httpclient.i0;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public interface BookingApiErrorMessageInterface {

    public static final class ErrorMessage {
        public final String body;
        public final String title;

        public ErrorMessage(String str, String str2) {
            this.title = str;
            this.body = str2;
        }

        public String getBody() {
            return this.body;
        }

        public String getTitle() {
            return this.title;
        }
    }

    ErrorMessage getMessage(BookingApiErrorType bookingApiErrorType);

    ErrorMessage getMessage(i0.a aVar);

    ErrorMessage getMessage(String str);
}

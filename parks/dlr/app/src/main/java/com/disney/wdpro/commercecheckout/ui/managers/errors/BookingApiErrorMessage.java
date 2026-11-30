package com.disney.wdpro.commercecheckout.ui.managers.errors;

import com.disney.wdpro.commercecheckout.ui.model.ErrorMessage;
import com.disney.wdpro.httpclient.i0;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface BookingApiErrorMessage {
    ErrorMessage getMessage(BookingApiErrorType bookingApiErrorType);

    ErrorMessage getMessage(i0.a aVar);

    ErrorMessage getMessage(String str);

    void init(String str);
}

package com.disney.wdpro.commercecheckout.ui.managers.errors;

import com.disney.wdpro.commercecheckout.ui.model.ErrorMessage;
import com.disney.wdpro.httpclient.h0;

/* JADX INFO: loaded from: classes35.dex */
public interface BookingApiErrorMessage {
    ErrorMessage getMessage(BookingApiErrorType bookingApiErrorType);

    ErrorMessage getMessage(h0.a aVar);

    ErrorMessage getMessage(String str);

    void init(String str);
}

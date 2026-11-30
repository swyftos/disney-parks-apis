package com.disney.wdpro.commercecheckout.ui.handlers.errors;

import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorMessage;
import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorType;
import com.disney.wdpro.commercecheckout.ui.model.ErrorMessage;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class IOExceptionMessageHandler implements ErrorMessageHandler {
    @Override // com.disney.wdpro.commercecheckout.ui.handlers.errors.ErrorMessageHandler
    public ErrorMessage handle(Throwable th, BookingApiErrorMessage bookingApiErrorMessage) {
        ErrorMessage message = bookingApiErrorMessage.getMessage(BookingApiErrorType.CONNECTION_ISSUE);
        String.format(ErrorMessageHandler.GENERAL_ERROR_LOG_FORMAT, "IO", th.toString(), th.getMessage());
        return message;
    }
}

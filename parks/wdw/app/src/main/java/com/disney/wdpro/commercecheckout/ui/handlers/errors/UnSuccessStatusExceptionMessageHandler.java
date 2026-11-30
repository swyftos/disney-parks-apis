package com.disney.wdpro.commercecheckout.ui.handlers.errors;

import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorMessage;
import com.disney.wdpro.commercecheckout.ui.managers.errors.BookingApiErrorType;
import com.disney.wdpro.commercecheckout.ui.model.ErrorMessage;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: classes35.dex */
public class UnSuccessStatusExceptionMessageHandler implements ErrorMessageHandler {
    private static final String HTTP_ERROR_LOG_FORMAT = "Error: PurchaseTicketOrder() - Type: %s - Title: %s - Message: %s - Debug Description: %s Http Status code %s";
    private static final String NO_AVAIL_CAPACITY_SYSTEM_ERROR_CODE = "074663";
    private static final String UNKNOWN_HTPP_ERROR_LOG_FORMAT = "Error Unknown: PurchaseTicketOrder() - HTTP Status: %s - Status Message: %s - Exception: %s - Exception Message: %s";

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.errors.ErrorMessageHandler
    public ErrorMessage handle(Throwable th, BookingApiErrorMessage bookingApiErrorMessage) {
        ErrorMessage message = bookingApiErrorMessage.getMessage(BookingApiErrorType.UNKNOWN);
        if (th instanceof i0) {
            i0 i0Var = (i0) th;
            h0 h0Var = (h0) i0Var.getServiceError();
            List<h0.a> errors = h0Var != null ? h0Var.getErrors() : null;
            if (errors != null && !errors.isEmpty()) {
                h0.a aVar = (h0.a) h0Var.getErrors().get(0);
                ErrorMessage message2 = bookingApiErrorMessage.getMessage(aVar);
                for (h0.a aVar2 : errors) {
                    String strE = y.e(aVar.getMessage());
                    if (NO_AVAIL_CAPACITY_SYSTEM_ERROR_CODE.equals(aVar2.getSystemErrorCode())) {
                        message2 = bookingApiErrorMessage.getMessage(BookingApiErrorType.NO_AVAIL_CAPACITY);
                    }
                    String.format(HTTP_ERROR_LOG_FORMAT, aVar2.getTypeId(), message2.getTitle(), message2.getBody(), strE, Integer.valueOf(i0Var.getStatusCode()));
                }
                return message2;
            }
            String.format(UNKNOWN_HTPP_ERROR_LOG_FORMAT, Integer.valueOf(i0Var.getStatusCode()), i0Var.getStatusMessage(), i0Var.toString(), i0Var.getMessage());
        }
        return message;
    }
}

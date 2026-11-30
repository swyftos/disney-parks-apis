package com.disney.wdpro.commercecheckout.ui.managers.errors;

import com.google.common.base.h;
import com.google.common.base.p;
import com.google.common.base.y;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public enum BookingApiErrorType {
    PAYMENT_AUTHORIZER_OFFLINE,
    PAYMENT_BAD_EXPIRATION_DATE,
    PAYMENT_DECLINED,
    BOOKING_PAYMENT_FAILED_CC_DECLINED,
    BOOKING_PAYMENT_FAILED_BAD_EXPIRATION_DATE,
    BOOKING_PAYMENT_FAILED_FAILED_AUTHORIZATION,
    BOOKING_STATUS_FAILED,
    UNEXPECTED_ERROR,
    SYSTEM_UNAVAILABLE,
    SYSTEM_ERROR,
    MISMATCH_EMAIL,
    MISSING_CONFIRMATION_EMAIL,
    INVALID_EMAIL,
    INVALID_LENGTH,
    MISSING_OR_BLANK_FIRST_NAME,
    MISSING_OR_BLANK_LAST_NAME,
    INVALID_TERMS_AND_CONDITIONS_ID,
    MISSING_TERMS_AND_CONDITIONS_ID,
    MISSING_REQUIRED_FIELD,
    FIELD_VALIDATION_ERRORS,
    ISSUE_WITH_PHONE_NUMBER,
    BILLING_ADDRESS_NOT_FLORIDA,
    BILLING_ADDRESS_NOT_CALIFORNIA,
    BILLING_ADDRESS_NOT_CANADA,
    BILLING_ADDRESS_NOT_SOUTHERN_CALIFORNIA,
    DEGEA_FULFILLMENT_FINALIZE_ERROR,
    NO_AVAIL_CAPACITY,
    UNKNOWN,
    CONNECTION_ISSUE;

    public static BookingApiErrorType findById(String str) {
        BookingApiErrorType bookingApiErrorType = UNKNOWN;
        if (!y.b(str)) {
            p pVarB = h.b(BookingApiErrorType.class, str);
            if (pVarB.d()) {
                return (BookingApiErrorType) pVarB.c();
            }
        }
        return bookingApiErrorType;
    }
}

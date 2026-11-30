package com.disney.wdpro.commercecheckout.ui.managers.errors;

import android.content.Context;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.model.ErrorMessage;
import com.disney.wdpro.commercecheckout.util.EnumUtils;
import com.google.common.collect.q1;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ErrorMessageProvider {
    private CheckoutResourceManager checkoutResourceManager;
    private Context context;

    @Inject
    public ErrorMessageProvider(Context context, CheckoutResourceManager checkoutResourceManager) {
        this.context = context;
        this.checkoutResourceManager = checkoutResourceManager;
    }

    private EnumMap<BookingApiErrorType, ErrorMessage> createMessageMap(String str) {
        EnumMap<BookingApiErrorType, ErrorMessage> enumMapS = q1.s(BookingApiErrorType.class);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_AUTHORIZER_OFFLINE, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_BAD_EXPIRATION_DATE, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_DECLINED, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_CC_DECLINED, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_BAD_EXPIRATION_DATE, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BOOKING_STATUS_FAILED, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PENDING_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.UNEXPECTED_ERROR, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.SYSTEM_UNAVAILABLE, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.SYSTEM_ERROR, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.MISMATCH_EMAIL, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.MISSING_CONFIRMATION_EMAIL, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.INVALID_EMAIL, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.MISSING_OR_BLANK_FIRST_NAME, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.MISSING_OR_BLANK_LAST_NAME, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.INVALID_TERMS_AND_CONDITIONS_ID, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.MISSING_TERMS_AND_CONDITIONS_ID, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.MISSING_REQUIRED_FIELD, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.FIELD_VALIDATION_ERRORS, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_FAILED_AUTHORIZATION, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.INVALID_LENGTH, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.ISSUE_WITH_PHONE_NUMBER, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PHONE_NUMBER_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_FLORIDA, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.FLORIDA_ADDRESS_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_SOUTHERN_CALIFORNIA, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.SOCAL_ADDRESS_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_CALIFORNIA, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.CALIFORNIA_ADDRESS_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_CANADA, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.CANADA_ADDRESS_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.DEGEA_FULFILLMENT_FINALIZE_ERROR, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.PAYMENT_INFORMATION_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), true);
        putToMap(enumMapS, BookingApiErrorType.NO_AVAIL_CAPACITY, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.NO_AVAIL_ERROR_MESSAGE));
        putToMap(enumMapS, BookingApiErrorType.UNKNOWN, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_MESSAGE), str);
        putToMap(enumMapS, BookingApiErrorType.CONNECTION_ISSUE, this.context, this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.COMMON_ERROR_TITLE), this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.NO_INTERNET_ERROR_MESSAGE), str);
        return enumMapS;
    }

    private <K extends Enum<K>> void putToMap(EnumMap<K, ErrorMessage> enumMap, K k, Context context, String str, String str2, String str3) {
        putToMap(enumMap, k, context, str, str2, str3, false);
    }

    public Map<String, BookingApiErrorType> createServiceErrorCodeToBookingErrorType() {
        HashMap mapT = q1.t();
        BookingApiErrorType bookingApiErrorType = BookingApiErrorType.ISSUE_WITH_PHONE_NUMBER;
        mapT.put("072113", bookingApiErrorType);
        mapT.put("072122", bookingApiErrorType);
        mapT.put("072123", bookingApiErrorType);
        mapT.put("073146", bookingApiErrorType);
        BookingApiErrorType bookingApiErrorType2 = BookingApiErrorType.BILLING_ADDRESS_NOT_FLORIDA;
        mapT.put("072312", bookingApiErrorType2);
        mapT.put("074443", bookingApiErrorType2);
        BookingApiErrorType bookingApiErrorType3 = BookingApiErrorType.BILLING_ADDRESS_NOT_SOUTHERN_CALIFORNIA;
        mapT.put("072313", bookingApiErrorType3);
        mapT.put("072143", bookingApiErrorType3);
        mapT.put("072316", BookingApiErrorType.BILLING_ADDRESS_NOT_CALIFORNIA);
        mapT.put("072314", BookingApiErrorType.BILLING_ADDRESS_NOT_CANADA);
        return mapT;
    }

    public EnumMap<BookingApiErrorType, ErrorMessage> getBookingErrorMessage(String str) {
        return EnumUtils.checkMapMatchToEnum(BookingApiErrorType.class, createMessageMap(str));
    }

    private <K extends Enum<K>> void putToMap(EnumMap<K, ErrorMessage> enumMap, K k, Context context, String str, String str2) {
        putToMap(enumMap, k, context, str, str2, null, false);
    }

    private <K extends Enum<K>> void putToMap(EnumMap<K, ErrorMessage> enumMap, K k, Context context, String str, String str2, boolean z) {
        putToMap(enumMap, k, context, str, str2, null, z);
    }

    private <K extends Enum<K>> void putToMap(EnumMap<K, ErrorMessage> enumMap, K k, Context context, String str, String str2, String str3, boolean z) {
        if (str3 != null) {
            str2 = str2.replace("[number]", str3);
        }
        enumMap.put((Enum) k, new ErrorMessage(str, str2, z));
    }
}

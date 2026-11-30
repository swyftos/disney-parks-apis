package com.disney.wdpro.ap_commerce_checkout.errors;

import android.content.Context;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorType;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.Formatters;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.MessageFormatter;
import com.disney.wdpro.base_sales_ui_lib.utils.EnumUtils;
import com.disney.wdpro.httpclient.i0;
import com.google.common.collect.q1;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class BookingApiErrorMessageProviderAPRenewal implements BookingApiErrorMessageInterface {
    private static final Map<String, BookingApiErrorType> SERVICE_ERROR_CODE_TO_BOOKING_ERROR_TYPE = createServiceErrorCodeToBookingErrorType();
    private final EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> messageMap;

    public BookingApiErrorMessageProviderAPRenewal(Context context, Formatters formatters) {
        this.messageMap = EnumUtils.checkMapMatchToEnum(BookingApiErrorType.class, createMessageMap(context, formatters));
    }

    private static EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> createMessageMap(Context context, Formatters formatters) {
        EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> enumMapS = q1.s(BookingApiErrorType.class);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_AUTHORIZER_OFFLINE, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_service_outage_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_BAD_EXPIRATION_DATE, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_DECLINED, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_CC_DECLINED, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_BAD_EXPIRATION_DATE, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.UNEXPECTED_ERROR, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_service_outage_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.SYSTEM_UNAVAILABLE, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_service_timeout_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.SYSTEM_ERROR, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_service_outage_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISMATCH_EMAIL, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_CONFIRMATION_EMAIL, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.INVALID_EMAIL, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_OR_BLANK_FIRST_NAME, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_OR_BLANK_LAST_NAME, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.INVALID_TERMS_AND_CONDITIONS_ID, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_TERMS_AND_CONDITIONS_ID, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_REQUIRED_FIELD, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_missing_required_field_message);
        putToMap(enumMapS, BookingApiErrorType.FIELD_VALIDATION_ERRORS, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_missing_required_field_message);
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_FAILED_AUTHORIZATION, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.INVALID_LENGTH, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.ISSUE_WITH_PHONE_NUMBER, context, R.string.ticket_sales_payment_information_title, R.string.ap_commerce_phone_issue_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_FLORIDA, context, R.string.ticket_sales_payment_information_title, R.string.ap_commerce_billing_address_florida_validation_message);
        putToMap(enumMapS, BookingApiErrorType.PASSHOLDER_ADDRESS_NOT_FLORIDA, context, R.string.ticket_sales_payment_information_title, R.string.ap_commerce_passholder_address_florida_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_SOUTHERN_CALIFORNIA, context, R.string.ticket_sales_payment_information_title, R.string.ap_commerce_billing_address_southern_california_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_CANADA, context, R.string.ticket_sales_payment_information_title, R.string.ap_commerce_billing_address_canadian_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_CALIFORNIA, context, R.string.ticket_sales_payment_information_title, R.string.ap_commerce_billing_address_california_validation_message);
        putToMap(enumMapS, BookingApiErrorType.UNKNOWN, context, R.string.ticket_sales_try_again_title, R.string.ticket_sales_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        return enumMapS;
    }

    private static Map<String, BookingApiErrorType> createServiceErrorCodeToBookingErrorType() {
        HashMap mapT = q1.t();
        BookingApiErrorType bookingApiErrorType = BookingApiErrorType.ISSUE_WITH_PHONE_NUMBER;
        mapT.put("072113", bookingApiErrorType);
        mapT.put("072122", bookingApiErrorType);
        mapT.put("072123", bookingApiErrorType);
        mapT.put("073146", bookingApiErrorType);
        mapT.put("072312", BookingApiErrorType.BILLING_ADDRESS_NOT_FLORIDA);
        mapT.put("074443", BookingApiErrorType.PASSHOLDER_ADDRESS_NOT_FLORIDA);
        mapT.put("072313", BookingApiErrorType.BILLING_ADDRESS_NOT_SOUTHERN_CALIFORNIA);
        mapT.put("072314", BookingApiErrorType.BILLING_ADDRESS_NOT_CANADA);
        mapT.put("072316", BookingApiErrorType.BILLING_ADDRESS_NOT_CALIFORNIA);
        return mapT;
    }

    private static <K extends Enum<K>> void putToMap(EnumMap<K, BookingApiErrorMessageInterface.ErrorMessage> enumMap, K k, Context context, int i, int i2, MessageFormatter messageFormatter) {
        String string = context.getResources().getString(i2);
        if (messageFormatter != null) {
            string = messageFormatter.format(string);
        }
        enumMap.put((Enum) k, new BookingApiErrorMessageInterface.ErrorMessage(context.getResources().getString(i), string));
    }

    public BookingApiErrorMessageInterface.ErrorMessage getMessage(BookingApiErrorType bookingApiErrorType) {
        EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> enumMap = this.messageMap;
        if (bookingApiErrorType == null) {
            bookingApiErrorType = BookingApiErrorType.UNKNOWN;
        }
        return enumMap.get(bookingApiErrorType);
    }

    public BookingApiErrorMessageInterface.ErrorMessage getMessage(i0.a aVar) {
        BookingApiErrorType bookingApiErrorTypeFindById = SERVICE_ERROR_CODE_TO_BOOKING_ERROR_TYPE.get(aVar.getSystemErrorCode());
        if (bookingApiErrorTypeFindById == null) {
            bookingApiErrorTypeFindById = BookingApiErrorType.findById(aVar.getTypeId());
        }
        return getMessage(bookingApiErrorTypeFindById);
    }

    private static <K extends Enum<K>> void putToMap(EnumMap<K, BookingApiErrorMessageInterface.ErrorMessage> enumMap, K k, Context context, int i, int i2) {
        putToMap(enumMap, k, context, i, i2, null);
    }

    public BookingApiErrorMessageInterface.ErrorMessage getMessage(String str) {
        throw new UnsupportedOperationException("Please use getMessage(ServerError.Error serverError)");
    }
}

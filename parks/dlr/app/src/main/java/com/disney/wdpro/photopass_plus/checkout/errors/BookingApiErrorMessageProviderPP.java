package com.disney.wdpro.photopass_plus.checkout.errors;

import android.content.Context;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorType;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.Formatters;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.MessageFormatter;
import com.disney.wdpro.base_sales_ui_lib.utils.EnumUtils;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.localization.PhotoPassGlueTextExtensionsKt;
import com.google.common.collect.q1;
import java.util.EnumMap;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class BookingApiErrorMessageProviderPP implements BookingApiErrorMessageInterface {
    private final EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> messageMap;

    public BookingApiErrorMessageProviderPP(Context context, Formatters formatters) {
        this.messageMap = EnumUtils.checkMapMatchToEnum(BookingApiErrorType.class, createMessageMap(context, formatters));
    }

    private static EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> createMessageMap(Context context, Formatters formatters) {
        EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> enumMapS = q1.s(BookingApiErrorType.class);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_AUTHORIZER_OFFLINE, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_BAD_EXPIRATION_DATE, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.PAYMENT_DECLINED, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_CC_DECLINED, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_BAD_EXPIRATION_DATE, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.UNEXPECTED_ERROR, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.SYSTEM_UNAVAILABLE, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.SYSTEM_ERROR, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISMATCH_EMAIL, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_CONFIRMATION_EMAIL, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.INVALID_EMAIL, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_OR_BLANK_FIRST_NAME, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_OR_BLANK_LAST_NAME, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.INVALID_TERMS_AND_CONDITIONS_ID, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_TERMS_AND_CONDITIONS_ID, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        putToMap(enumMapS, BookingApiErrorType.MISSING_REQUIRED_FIELD, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_missing_required_field_message);
        putToMap(enumMapS, BookingApiErrorType.FIELD_VALIDATION_ERRORS, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_missing_required_field_message);
        putToMap(enumMapS, BookingApiErrorType.BOOKING_PAYMENT_FAILED_FAILED_AUTHORIZATION, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.INVALID_LENGTH, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_service_payment_validation_message);
        putToMap(enumMapS, BookingApiErrorType.ISSUE_WITH_PHONE_NUMBER, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_common_error_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_FLORIDA, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_common_error_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_SOUTHERN_CALIFORNIA, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_common_error_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_CALIFORNIA, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_common_error_message);
        putToMap(enumMapS, BookingApiErrorType.BILLING_ADDRESS_NOT_CANADA, context, R.string.ticket_sales_payment_information_title, R.string.commerce_billing_address_canadian_validation_message);
        putToMap(enumMapS, BookingApiErrorType.PASSHOLDER_ADDRESS_NOT_FLORIDA, context, R.string.ticket_sales_payment_information_title, R.string.ticket_sales_common_error_message);
        putToMap(enumMapS, BookingApiErrorType.UNKNOWN, context, R.string.ticket_sales_try_again_title, R.string.photo_pass_plus_common_error_message, formatters.helpDeskPhoneNumberFormatter);
        return enumMapS;
    }

    private static <K extends Enum<K>> void putToMap(EnumMap<K, BookingApiErrorMessageInterface.ErrorMessage> enumMap, K k, Context context, int i, int i2, MessageFormatter messageFormatter) {
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getResources().getString(i2));
        if (messageFormatter != null) {
            strAsPhotoPassGlueText = messageFormatter.format(strAsPhotoPassGlueText);
        }
        enumMap.put((Enum) k, new BookingApiErrorMessageInterface.ErrorMessage(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(context.getResources().getString(i)), strAsPhotoPassGlueText));
    }

    public BookingApiErrorMessageInterface.ErrorMessage getMessage(BookingApiErrorType bookingApiErrorType) {
        EnumMap<BookingApiErrorType, BookingApiErrorMessageInterface.ErrorMessage> enumMap = this.messageMap;
        if (bookingApiErrorType == null) {
            bookingApiErrorType = BookingApiErrorType.UNKNOWN;
        }
        return enumMap.get(bookingApiErrorType);
    }

    public BookingApiErrorMessageInterface.ErrorMessage getMessage(i0.a aVar) {
        return getMessage(aVar.getTypeId());
    }

    public BookingApiErrorMessageInterface.ErrorMessage getMessage(String str) {
        return getMessage(BookingApiErrorType.findById(str));
    }

    private static <K extends Enum<K>> void putToMap(EnumMap<K, BookingApiErrorMessageInterface.ErrorMessage> enumMap, K k, Context context, int i, int i2) {
        putToMap(enumMap, k, context, i, i2, null);
    }
}

package com.disney.wdpro.ap_commerce_checkout;

import android.content.Context;
import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.StringNameBuilder;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils;
import com.google.common.base.p;
import com.google.common.base.y;
import java.security.InvalidParameterException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ApUtils {
    public static final int INVALID_VALUE = -1;
    private static final String STRING_ADDRESS_PATTERN = "%s %s %s\n%s, %s %s";
    private static Random random = new Random();

    /* JADX INFO: renamed from: com.disney.wdpro.ap_commerce_checkout.ApUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.ANNUAL_PASS_RENEWALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_UPGRADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.ANNUAL_PASS_SALES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private ApUtils() {
    }

    public static String buildStringAddress(Address address) {
        if (address != null) {
            return String.format(STRING_ADDRESS_PATTERN, y.e(address.getLine1()), y.e(address.getLine2()), y.e(address.getLine3()), y.e(address.getCity()), y.e(address.getStateOrProvince()), y.e(address.getPostalCode()));
        }
        return null;
    }

    public static String buildStringAddressContentDescription(Address address, String str) {
        if (address != null) {
            return String.format(STRING_ADDRESS_PATTERN, y.e(address.getLine1()), y.e(address.getLine2()), y.e(address.getLine3()), y.e(address.getCity()), y.e(address.getStateOrProvince()), StringUtils.separate(y.e(address.getPostalCode()), str));
        }
        return null;
    }

    public static String buildStringBirthDate(p<Calendar> pVar) {
        if (pVar.d()) {
            return new x().E().format(((Calendar) pVar.c()).getTime());
        }
        return null;
    }

    public static String buildStringName(PersonName personName) {
        return new StringNameBuilder(personName).needTitle().needFirstName().needMiddleName().needLastName().needSuffix().buildStringName();
    }

    public static String buildStringPhone(Phone phone, Context context) {
        if (phone != null) {
            return PhoneNumberUtils.formatNumber(phone.getNumber(), Locale.getDefault().getCountry());
        }
        return null;
    }

    public static Calendar getBirthdateCalendar(String str) throws ParseException {
        Date date = new SimpleDateFormat("yyyy-MM-dd").parse(str);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar;
    }

    public static int getRandomNumber() {
        return random.nextInt();
    }

    public static int getWelcomeConfirmationResource(ProductCategoryType productCategoryType) throws InvalidParameterException {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryType.ordinal()];
        if (i == 1) {
            return R.string.ap_renewal_welcome_message;
        }
        if (i == 2 || i == 3) {
            return R.string.ap_sales_upgrades_welcome_message;
        }
        throw new InvalidParameterException("Unsupported product category type.");
    }
}

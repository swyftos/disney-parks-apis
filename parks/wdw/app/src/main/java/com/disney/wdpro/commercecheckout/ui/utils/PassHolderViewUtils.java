package com.disney.wdpro.commercecheckout.ui.utils;

import android.content.Context;
import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.commerce_hybrid_ui.common.config.CommerceHybridConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.views.PassHolderViewItem;
import com.disney.wdpro.commercecheckout.util.StringNameBuilder;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.profile_ui.utils.PhoneUtils;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.common.base.p;
import com.google.common.base.y;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes35.dex */
public final class PassHolderViewUtils {
    private static final String STRING_ADDRESS_PATTERN = "%s %s %s\n%s, %s %s";

    private PassHolderViewUtils() {
    }

    public static void BuildAvatarView(String str, PassHolderViewItem passHolderViewItem, String str2) {
        if (CommerceHybridConstants.WDW_DESTINATION_CODE.equals(str)) {
            passHolderViewItem.setAvatar(str2, R.drawable.default_avatar);
        }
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
        return new StringNameBuilder(personName).needFirstName().needMiddleName().needLastName().needSuffix().buildStringName();
    }

    public static String buildStringPhone(Phone phone, Context context, Profile profile) {
        if (phone == null) {
            return null;
        }
        if (PhoneNumberUtils.formatNumber(getCountryDialCode(profile) + phone.getNumber(), Locale.getDefault().getCountry()) != null) {
            return null;
        }
        return PhoneUtils.formatPhoneNumber(getCountryDialCode(profile) + phone.getNumber(), context);
    }

    public static String getCountryDialCode(Profile profile) {
        if (CollectionUtils.isEmpty(profile.getPhones())) {
            return "";
        }
        return "+" + ((Phone) profile.getPhones().get(0)).getInternationalPrefix();
    }
}

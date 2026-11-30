package com.disney.wdpro.dine.mvvm.common.model;

import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.commons.utils.d;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.BookingConfirmUserModel;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Avatar;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.util.ProfileUtils;
import com.google.common.base.p;
import com.google.common.base.y;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0001*\u00020\b\u001a\f\u0010\t\u001a\u0004\u0018\u00010\u0002*\u00020\n\u001a\u0014\u0010\u000b\u001a\u00020\u0005*\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001\u001a \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001¨\u0006\u0013"}, d2 = {"getPhoneCountryCode", "", "Lcom/disney/wdpro/service/model/Profile;", "getPhoneNumberString", "length", "", "regex", "getNumberStripSeparators", "Lcom/disney/wdpro/service/model/Phone;", "getProfile", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "calculateAge", "dateOfBirth", "updateProfileInfo", "", "currentUser", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/BookingConfirmUserModel;", "profile", "userSwid", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ProfileExtensionsKt {
    public static final int calculateAge(@NotNull Profile profile, @Nullable String str) {
        Intrinsics.checkNotNullParameter(profile, "<this>");
        if (y.b(str)) {
            return 0;
        }
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setTimeInMillis(new SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(str).getTime());
            return ProfileUtils.INSTANCE.calculateAge(calendar);
        } catch (ParseException unused) {
            return 0;
        }
    }

    @NotNull
    public static final String getNumberStripSeparators(@NotNull Phone phone) {
        Intrinsics.checkNotNullParameter(phone, "<this>");
        if (phone.getNumber() == null) {
            return "";
        }
        String number = phone.getNumber();
        Intrinsics.checkNotNull(number);
        int length = number.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            String number2 = phone.getNumber();
            Intrinsics.checkNotNull(number2);
            char cCharAt = number2.charAt(i);
            int iDigit = Character.digit(cCharAt, 10);
            if (iDigit != -1) {
                sb.append(iDigit);
            } else if (('0' <= cCharAt && cCharAt < ':') || cCharAt == '*' || cCharAt == '#' || cCharAt == '+' || cCharAt == 'N' || cCharAt == ';' || cCharAt == ',') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final String getPhoneCountryCode(@NotNull Profile profile) {
        String countryCode;
        Intrinsics.checkNotNullParameter(profile, "<this>");
        return (d.a(profile.getPhones()) || (countryCode = ((Phone) profile.getPhones().get(0)).getCountryCode()) == null) ? "" : countryCode;
    }

    @NotNull
    public static final String getPhoneNumberString(@NotNull Profile profile) {
        Intrinsics.checkNotNullParameter(profile, "<this>");
        return d.a(profile.getPhones()) ? "" : getNumberStripSeparators((Phone) profile.getPhones().get(0));
    }

    @Nullable
    public static final Profile getProfile(@NotNull ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<this>");
        try {
            return profileManager.getAggregatedProfile();
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public static final void updateProfileInfo(@NotNull BookingConfirmUserModel bookingConfirmUserModel, @NotNull Profile profile, @Nullable String str) {
        String str2;
        String str3;
        p lastName;
        p firstName;
        Intrinsics.checkNotNullParameter(bookingConfirmUserModel, "currentUser");
        Intrinsics.checkNotNullParameter(profile, "profile");
        if (str == null) {
            str = "";
        }
        bookingConfirmUserModel.setSwid(str);
        bookingConfirmUserModel.setXid(profile.getXid());
        PersonName name = profile.getName();
        if (name == null || (firstName = name.getFirstName()) == null || (str2 = (String) firstName.g("")) == null) {
            str2 = "";
        }
        bookingConfirmUserModel.setFirstName(str2);
        PersonName name2 = profile.getName();
        if (name2 == null || (lastName = name2.getLastName()) == null || (str3 = (String) lastName.g("")) == null) {
            str3 = "";
        }
        bookingConfirmUserModel.setLastName(str3);
        String email = profile.getEmail();
        if (email == null) {
            email = "";
        }
        bookingConfirmUserModel.setEmail(email);
        Avatar avatar = profile.getAvatar();
        String id = avatar != null ? avatar.getId() : null;
        bookingConfirmUserModel.setAvatarId(id != null ? id : "");
        bookingConfirmUserModel.setAge(calculateAge(profile, profile.getDateOfBirth()));
        bookingConfirmUserModel.populatePhoneDetails(profile.getPhones());
    }

    @NotNull
    public static final String getPhoneNumberString(@NotNull Profile profile, int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(profile, "<this>");
        Intrinsics.checkNotNullParameter(str, "regex");
        if (d.a(profile.getPhones())) {
            return "";
        }
        for (Phone phone : profile.getPhones()) {
            String number = phone.getNumber();
            if (number != null) {
                String strStripSeparators = PhoneNumberUtils.stripSeparators(StringsKt.trim((CharSequence) number).toString());
                if (strStripSeparators.length() == i && new com.disney.wdpro.support.input.validation.d(str).validate(strStripSeparators) && Intrinsics.areEqual(phone.getType(), "MOBILE")) {
                    Intrinsics.checkNotNull(strStripSeparators);
                    return strStripSeparators;
                }
            }
        }
        return "";
    }
}

package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import android.content.res.Resources;
import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.R$array;
import com.disney.wdpro.profile_ui.R$integer;
import com.disney.wdpro.profile_ui.ui.validation.PhoneNumberValidatorFactory;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker;
import com.disney.wdpro.support.international_phone_numbers.UICountry;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhoneUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/PhoneUtils;", "", "<init>", "()V", "", FeatureFlag.PROPERTIES_TYPE_NUMBER, "Landroid/content/Context;", "context", "formatPhoneNumber", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/res/Resources;", "resources", "", "Lcom/disney/wdpro/support/international_phone_numbers/UICountry;", "getCountriesWithDialCodes", "(Landroid/content/res/Resources;)Ljava/util/List;", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumberPicker;", "countryPicker", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "phoneField", "Lcom/disney/wdpro/service/model/Phone;", "phone", "countryCode", "", "setPhoneNumber", "(Landroid/content/Context;Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumberPicker;Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;Lcom/disney/wdpro/service/model/Phone;Ljava/lang/String;)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPhoneUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneUtils.kt\ncom/disney/wdpro/profile_ui/utils/PhoneUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n11065#2:93\n11400#2,3:94\n1#3:97\n*S KotlinDebug\n*F\n+ 1 PhoneUtils.kt\ncom/disney/wdpro/profile_ui/utils/PhoneUtils\n*L\n48#1:93\n48#1:94,3\n*E\n"})
public final class PhoneUtils {
    public static final PhoneUtils INSTANCE = new PhoneUtils();

    private PhoneUtils() {
    }

    @JvmStatic
    public static final String formatPhoneNumber(String number, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (number == null || number.length() != context.getResources().getInteger(R$integer.max_length_phone)) {
            return number;
        }
        String strSubstring = number.substring(0, 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = number.substring(3, 6);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String strSubstring3 = number.substring(6);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        return new MessageFormat("({0}) {1}-{2}").format(new String[]{strSubstring, strSubstring2, strSubstring3});
    }

    @JvmStatic
    public static final List<UICountry> getCountriesWithDialCodes(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        String[] stringArray = resources.getStringArray(R$array.profile_country_codes_names_and_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "resources.getStringArray…codes_names_and_prefixes)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            Intrinsics.checkNotNullExpressionValue(str, "countryString");
            List listSplit$default = StringsKt.split$default(str, new String[]{"|"}, false, 0, 6, (Object) null);
            arrayList.add(new UICountry((String) listSplit$default.get(1), (String) listSplit$default.get(0), (String) listSplit$default.get(2)));
        }
        return arrayList;
    }

    @JvmStatic
    public static final void setPhoneNumber(Context context, InternationalPhoneNumberPicker countryPicker, AbstractFloatLabelTextField phoneField, Phone phone, String countryCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(countryPicker, "countryPicker");
        Intrinsics.checkNotNullParameter(phoneField, "phoneField");
        if (phone != null) {
            phoneField.setText(formatPhoneNumber(phone.getNumber(), context));
            phoneField.setTag(phone);
            String countryCode2 = phone.getCountryCode();
            if (countryCode2 != null) {
                countryCode = countryCode2;
            }
        }
        countryPicker.setSelectedCountryByCountryCode(countryCode);
        phoneField.addValidator(PhoneNumberValidatorFactory.getValidator(context, countryCode));
        phoneField.displayValidationStatus();
    }
}

package com.disney.wdpro.eservices_ui.commons.address.util;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextWatcher;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker;
import com.disney.wdpro.support.international_phone_numbers.e;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010!R\u0014\u0010#\u001a\u00020\u001f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/util/PhoneUtils;", "", "<init>", "()V", "", "number", "Landroid/content/Context;", "context", "formatPhoneNumber", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/res/Resources;", "resources", "", "Lcom/disney/wdpro/support/international_phone_numbers/e;", "getCountriesWithDialCodes", "(Landroid/content/res/Resources;)Ljava/util/List;", "Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumberPicker;", "countryPicker", "Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;", "phoneField", "Lcom/disney/wdpro/service/model/Phone;", OlciAnalyticsUtils.NOTIFICATIONS_KEY_PHONE_VALUE, "countryCode", "", "setPhoneNumber", "(Landroid/content/Context;Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumberPicker;Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;Lcom/disney/wdpro/service/model/Phone;Ljava/lang/String;)V", "numberPhoneTextField", "Landroid/text/TextWatcher;", "inputChangeListener", "addEntryChangeListener", "(Landroid/content/Context;Lcom/disney/wdpro/support/international_phone_numbers/InternationalPhoneNumberPicker;Lcom/disney/wdpro/support/input/AbstractFloatLabelTextField;Landroid/text/TextWatcher;)V", "", "COUNTRY_CODE_INDEX", "I", "COUNTRY_NAME_INDEX", "COUNTRY_DIAL_CODE_INDEX", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneUtils.kt\ncom/disney/wdpro/eservices_ui/commons/address/util/PhoneUtils\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n11561#2:140\n11896#2,3:141\n1#3:144\n*S KotlinDebug\n*F\n+ 1 PhoneUtils.kt\ncom/disney/wdpro/eservices_ui/commons/address/util/PhoneUtils\n*L\n85#1:140\n85#1:141,3\n*E\n"})
public final class PhoneUtils {
    private static final int COUNTRY_CODE_INDEX = 0;
    private static final int COUNTRY_DIAL_CODE_INDEX = 2;
    private static final int COUNTRY_NAME_INDEX = 1;

    @NotNull
    public static final PhoneUtils INSTANCE = new PhoneUtils();

    private PhoneUtils() {
    }

    @JvmStatic
    public static final void addEntryChangeListener(@NotNull final Context context, @NotNull InternationalPhoneNumberPicker countryPicker, @NotNull final AbstractFloatLabelTextField numberPhoneTextField, @NotNull final TextWatcher inputChangeListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(countryPicker, "countryPicker");
        Intrinsics.checkNotNullParameter(numberPhoneTextField, "numberPhoneTextField");
        Intrinsics.checkNotNullParameter(inputChangeListener, "inputChangeListener");
        countryPicker.l(new InternationalPhoneNumberPicker.a() { // from class: com.disney.wdpro.eservices_ui.commons.address.util.a
            public final void onSelectionChanged(Object obj) {
                PhoneUtils.addEntryChangeListener$lambda$0(numberPhoneTextField, inputChangeListener, context, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEntryChangeListener$lambda$0(AbstractFloatLabelTextField abstractFloatLabelTextField, TextWatcher textWatcher, Context context, Object obj) {
        abstractFloatLabelTextField.clearValidators();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.support.international_phone_numbers.UICountry");
        String strA = ((e) obj).a();
        if (strA == null || strA.length() == 0) {
            strA = null;
        }
        if (strA != null) {
            abstractFloatLabelTextField.addValidator(PhoneNumberValidatorFactory.getValidator(context, strA));
            abstractFloatLabelTextField.displayValidationStatus();
        }
        textWatcher.afterTextChanged(null);
    }

    @JvmStatic
    @Nullable
    public static final String formatPhoneNumber(@Nullable String number, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (number == null || number.length() != context.getResources().getInteger(R.integer.max_length_phone)) {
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
    @NotNull
    public static final List<e> getCountriesWithDialCodes(@NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        String[] stringArray = resources.getStringArray(R.array.profile_country_codes_names_and_prefixes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        for (String str : stringArray) {
            Intrinsics.checkNotNull(str);
            List listSplit$default = StringsKt.split$default(str, new String[]{Constants.PIPE_CHARACTER}, false, 0, 6, (Object) null);
            arrayList.add(new e((String) listSplit$default.get(1), (String) listSplit$default.get(0), (String) listSplit$default.get(2)));
        }
        return arrayList;
    }

    @JvmStatic
    public static final void setPhoneNumber(@NotNull Context context, @NotNull InternationalPhoneNumberPicker countryPicker, @NotNull AbstractFloatLabelTextField phoneField, @Nullable Phone phone, @Nullable String countryCode) {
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

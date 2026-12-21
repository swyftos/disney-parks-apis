package com.disney.wdpro.profile_ui.ui.validation;

import android.content.Context;
import android.content.res.Resources;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PhoneNumberValidatorFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/validation/PhoneNumberValidatorFactory;", "", "()V", "getValidator", "Lcom/disney/wdpro/support/input/validation/AbstractValidator;", "context", "Landroid/content/Context;", "isoCode", "", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PhoneNumberValidatorFactory {
    public static final PhoneNumberValidatorFactory INSTANCE = new PhoneNumberValidatorFactory();

    private PhoneNumberValidatorFactory() {
    }

    @JvmStatic
    public static final AbstractValidator getValidator(Context context, String isoCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (StringsKt.equals("US", isoCode, true) || StringsKt.equals("CA", isoCode, true)) {
            return new CountryPhoneValidator(10, resources.getString(R$string.profile_phone_invalid_n_digit, 10), resources.getString(R$string.profile_accessibility_phone_invalid), resources.getString(R$string.regex_us_ca_phone));
        }
        InternationalPhoneValidator internationalPhoneValidator = new InternationalPhoneValidator(5, 15, resources.getString(R$string.profile_international_phone_invalid));
        internationalPhoneValidator.setAccessibilityErrorMessage(resources.getString(R$string.profile_accessibility_international_phone_invalid));
        return internationalPhoneValidator;
    }
}

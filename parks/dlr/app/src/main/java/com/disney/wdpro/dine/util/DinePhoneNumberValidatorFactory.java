package com.disney.wdpro.dine.util;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.profile_ui.ui.validation.CountryPhoneValidator;
import com.disney.wdpro.profile_ui.ui.validation.InternationalPhoneValidator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/util/DinePhoneNumberValidatorFactory;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isoCode", "Lcom/disney/wdpro/support/input/validation/a;", "getValidator", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/support/input/validation/a;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePhoneNumberValidatorFactory {

    @NotNull
    public static final DinePhoneNumberValidatorFactory INSTANCE = new DinePhoneNumberValidatorFactory();

    private DinePhoneNumberValidatorFactory() {
    }

    @NotNull
    public final com.disney.wdpro.support.input.validation.a getValidator(@NotNull Context context, @Nullable String isoCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (StringsKt.equals(DineConstants.DEFAULT_COUNTRY_CODE, isoCode, true) || StringsKt.equals(DineConstants.CANADA_COUNTRY_CODE, isoCode, true)) {
            return new CountryPhoneValidator(10, resources.getString(R.string.dine_telephone_invalid), resources.getString(R.string.dine_telephone_invalid_accessibility), resources.getString(R.string.regex_us_ca_phone));
        }
        String string = resources.getString(R.string.dine_telephone_international);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = resources.getString(R.string.dine_telephone_international_accessibility);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        InternationalPhoneValidator internationalPhoneValidator = new InternationalPhoneValidator(5, 15, string);
        internationalPhoneValidator.setAccessibilityErrorMessage(string2);
        return internationalPhoneValidator;
    }
}

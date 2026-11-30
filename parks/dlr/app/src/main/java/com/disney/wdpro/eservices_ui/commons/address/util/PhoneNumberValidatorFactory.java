package com.disney.wdpro.eservices_ui.commons.address.util;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/util/PhoneNumberValidatorFactory;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isoCode", "Lcom/disney/wdpro/support/input/validation/a;", "getValidator", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/support/input/validation/a;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneNumberValidatorFactory {

    @NotNull
    public static final PhoneNumberValidatorFactory INSTANCE = new PhoneNumberValidatorFactory();

    private PhoneNumberValidatorFactory() {
    }

    @JvmStatic
    @NotNull
    public static final com.disney.wdpro.support.input.validation.a getValidator(@NotNull Context context, @Nullable String isoCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (StringsKt.equals(Constants.ISO_CODE_US, isoCode, true) || StringsKt.equals(Constants.ISO_CODE_CA, isoCode, true)) {
            return new CountryPhoneValidator(10, resources.getString(R.string.profile_phone_invalid_n_digit, 10), GlueTextUtilKt.asEServicesGlueText(resources.getString(R.string.profile_accessibility_phone_invalid)), resources.getString(R.string.regex_us_ca_phone));
        }
        InternationalPhoneValidator internationalPhoneValidator = new InternationalPhoneValidator(5, 15, GlueTextUtilKt.asEServicesGlueText(resources.getString(R.string.profile_international_phone_invalid)));
        internationalPhoneValidator.setAccessibilityErrorMessage(GlueTextUtilKt.asEServicesGlueText(resources.getString(R.string.profile_accessibility_international_phone_invalid)));
        return internationalPhoneValidator;
    }
}

package com.disney.wdpro.profile_ui.ui.validation;

import android.telephony.PhoneNumberUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.input.validation.RegExpValidator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CountryPhoneValidator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/validation/CountryPhoneValidator;", "Lcom/disney/wdpro/profile_ui/ui/validation/InternationalPhoneValidator;", "minimumPhoneNumber", "", "errorMessage", "", "accessibilityErrorMsg", "regex", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "regExpValidator", "Lcom/disney/wdpro/support/input/validation/RegExpValidator;", "validate", "", "phone", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CountryPhoneValidator extends InternationalPhoneValidator {
    private final RegExpValidator regExpValidator;

    public CountryPhoneValidator(int i, String str, String str2, String str3) {
        super(i, str);
        this.regExpValidator = new RegExpValidator(str3);
        this.accessibilityErrorMessage = str2;
    }

    @Override // com.disney.wdpro.profile_ui.ui.validation.InternationalPhoneValidator, com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String phone) {
        if (!super.validate(phone)) {
            return false;
        }
        RegExpValidator regExpValidator = this.regExpValidator;
        Intrinsics.checkNotNull(phone);
        return regExpValidator.validate(PhoneNumberUtils.stripSeparators(StringsKt.trim(phone).toString()));
    }
}

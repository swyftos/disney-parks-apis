package com.disney.wdpro.profile_ui.ui.validation;

import android.telephony.PhoneNumberUtils;
import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.support.input.validation.AbstractValidator;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: InternationalPhoneValidator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/profile_ui/ui/validation/InternationalPhoneValidator;", "Lcom/disney/wdpro/support/input/validation/AbstractValidator;", "minPhoneLength", "", InAppMessageBase.MESSAGE, "", "(ILjava/lang/String;)V", "maxPhoneLength", "(IILjava/lang/String;)V", "validate", "", "phone", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class InternationalPhoneValidator extends AbstractValidator {
    private final int maxPhoneLength;
    private final int minPhoneLength;

    public InternationalPhoneValidator(int i, int i2, String str) {
        super(str);
        this.minPhoneLength = i;
        this.maxPhoneLength = i2;
    }

    public InternationalPhoneValidator(int i, String str) {
        this(i, 15, str);
    }

    @Override // com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String phone) {
        if (phone == null || phone.length() == 0) {
            return false;
        }
        String strStripSeparators = PhoneNumberUtils.stripSeparators(StringsKt.trim(phone).toString());
        return PhoneNumberUtils.isGlobalPhoneNumber(strStripSeparators) && strStripSeparators.length() >= this.minPhoneLength && strStripSeparators.length() <= this.maxPhoneLength;
    }
}

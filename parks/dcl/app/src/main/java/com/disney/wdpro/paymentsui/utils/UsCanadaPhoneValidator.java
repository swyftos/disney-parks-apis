package com.disney.wdpro.paymentsui.utils;

import com.disney.wdpro.support.input.validation.LengthValidator;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.xdatavalidation.packet.ValidateElement;

/* JADX INFO: compiled from: UsCanadaPhoneValidator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "Lcom/disney/wdpro/support/input/validation/LengthValidator;", "()V", ValidateElement.ELEMENT, "", "input", "", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UsCanadaPhoneValidator extends LengthValidator {
    public UsCanadaPhoneValidator() {
        super(10);
    }

    @Override // com.disney.wdpro.support.input.validation.LengthValidator, com.disney.wdpro.support.input.validation.Validator
    public boolean validate(String input) throws IOException {
        String string;
        if (input != null) {
            StringBuilder sb = new StringBuilder();
            int length = input.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = input.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "filterTo(StringBuilder(), predicate).toString()");
        } else {
            string = null;
        }
        return super.validate(string);
    }
}

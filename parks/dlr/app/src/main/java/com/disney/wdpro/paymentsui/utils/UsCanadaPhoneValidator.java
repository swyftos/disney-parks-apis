package com.disney.wdpro.paymentsui.utils;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator;", "Lcom/disney/wdpro/support/input/validation/c;", "<init>", "()V", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUsCanadaPhoneValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UsCanadaPhoneValidator.kt\ncom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,9:1\n434#2:10\n507#2,5:11\n*S KotlinDebug\n*F\n+ 1 UsCanadaPhoneValidator.kt\ncom/disney/wdpro/paymentsui/utils/UsCanadaPhoneValidator\n*L\n7#1:10\n7#1:11,5\n*E\n"})
public final class UsCanadaPhoneValidator extends com.disney.wdpro.support.input.validation.c {
    public UsCanadaPhoneValidator() {
        super(10);
    }

    public boolean validate(@Nullable String input) throws IOException {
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
        } else {
            string = null;
        }
        return super.validate(string);
    }
}

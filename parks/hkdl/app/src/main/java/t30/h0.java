package t30;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lt30/h0;", "Lcom/disney/wdpro/support/input/validation/a;", "<init>", "()V", "", "input", "", "validate", "(Ljava/lang/String;)Z", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneValidator.kt\ncom/disney/wdpro/paymentsui/utils/PhoneValidator\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,13:1\n434#2:14\n507#2,5:15\n*S KotlinDebug\n*F\n+ 1 PhoneValidator.kt\ncom/disney/wdpro/paymentsui/utils/PhoneValidator\n*L\n11#1:14\n11#1:15,5\n*E\n"})
public final class h0 extends com.disney.wdpro.support.input.validation.a {
    public boolean validate(String input) throws IOException {
        if (input == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        int length = input.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = input.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        int length2 = sb.toString().length();
        return 5 <= length2 && length2 < 16;
    }
}

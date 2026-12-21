package com.disney.wdpro.profile_ui.utils;

import android.widget.EditText;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UkPostalCodeFormattingTextWatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/UkPostalCodeFormattingTextWatcher;", "Lcom/disney/wdpro/profile_ui/utils/AbstractPostalCodeTextWatcher;", "editText", "Landroid/widget/EditText;", "maxLength", "", "(Landroid/widget/EditText;I)V", "formatPostalCode", "", BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE, "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class UkPostalCodeFormattingTextWatcher extends AbstractPostalCodeTextWatcher {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UkPostalCodeFormattingTextWatcher(EditText editText, int i) {
        super(editText, i);
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    @Override // com.disney.wdpro.profile_ui.utils.AbstractPostalCodeTextWatcher
    public String formatPostalCode(String postalCode) {
        Intrinsics.checkNotNullParameter(postalCode, BaseTLSIdentity.CERT_ATTRIBUTE_POSTAL_CODE);
        String strReplace$default = StringsKt.replace$default(postalCode, " ", "", false, 4, (Object) null);
        if (strReplace$default.length() <= 4) {
            return strReplace$default;
        }
        String strSubstring = strReplace$default.substring(0, strReplace$default.length() - 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = strReplace$default.substring(strReplace$default.length() - 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + " " + strSubstring2;
    }
}

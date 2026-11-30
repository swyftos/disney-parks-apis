package com.disney.wdpro.eservices_ui.commons.address.util;

import android.widget.EditText;
import java.text.MessageFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/util/CanadaZipCodeFormattingTextWatcher;", "Lcom/disney/wdpro/eservices_ui/commons/address/util/AbstractPostalCodeTextWatcher;", "editText", "Landroid/widget/EditText;", "maxLength", "", "<init>", "(Landroid/widget/EditText;I)V", "formatPostalCode", "", "postalCode", "Companion", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CanadaZipCodeFormattingTextWatcher extends AbstractPostalCodeTextWatcher {

    @NotNull
    private static final String CANADA_ZIP_CODE_MESSAGE_FORMAT = "{0} {1}";

    @NotNull
    private static final int[] CANADA_ZIP_CODE_INDEX_FORMAT = {0, 3};

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanadaZipCodeFormattingTextWatcher(@NotNull EditText editText, int i) {
        super(editText, i);
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    @Override // com.disney.wdpro.eservices_ui.commons.address.util.AbstractPostalCodeTextWatcher
    @NotNull
    public String formatPostalCode(@NotNull String postalCode) {
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
        String strReplace$default = StringsKt.replace$default(postalCode, " ", "", false, 4, (Object) null);
        int length = strReplace$default.length();
        int[] iArr = CANADA_ZIP_CODE_INDEX_FORMAT;
        if (length > iArr[1]) {
            MessageFormat messageFormat = new MessageFormat(CANADA_ZIP_CODE_MESSAGE_FORMAT);
            String strSubstring = strReplace$default.substring(iArr[0], iArr[1]);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = strReplace$default.substring(iArr[1]);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            strReplace$default = messageFormat.format(new String[]{strSubstring, strSubstring2});
        }
        Intrinsics.checkNotNullExpressionValue(strReplace$default, "let(...)");
        return strReplace$default;
    }
}

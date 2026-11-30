package mr;

import android.widget.EditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lmr/i;", "Lmr/a;", "Landroid/widget/EditText;", "editText", "", "maxLength", "<init>", "(Landroid/widget/EditText;I)V", "", "postalCode", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Companion", "a", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(EditText editText, int i) {
        super(editText, i);
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    @Override // mr.a
    public String b(String postalCode) {
        Intrinsics.checkNotNullParameter(postalCode, "postalCode");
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

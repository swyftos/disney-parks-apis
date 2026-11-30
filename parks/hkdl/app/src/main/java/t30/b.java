package t30;

import android.content.Context;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import r30.DisplayCard;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "Lr30/b;", "card", "", "a", "(Landroid/view/View;Lr30/b;)Ljava/lang/String;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    public static final String a(View view, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(displayCard, "card");
        String strReplace = new Regex("[0-9](?!$)").replace(StringsKt.takeLast(displayCard.getDisplayNumber(), 4), "$0 ");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strReplace$default = StringsKt.replace$default(strReplace, "0", f0.d(context, "payment_zero"), false, 4, (Object) null);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return f0.d(context2, "payment_ending_in") + " " + strReplace$default;
    }
}

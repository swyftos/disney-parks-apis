package t30;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/widget/Button;", "", "enabled", "", "a", "(Landroid/widget/Button;Z)V", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class q {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void a(Button button, boolean z) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(button, "<this>");
        button.setEnabled(z);
        Drawable drawable = null;
        if (z) {
            Context context = button.getContext();
            if (context != null) {
                drawable = context.getDrawable(pm.d.dpay_blue_round_btn_enabled);
            }
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            Context context2 = button.getContext();
            if (context2 != null) {
                drawable = context2.getDrawable(pm.d.dpay_blue_round_btn_disabled);
            }
        }
        button.setBackground(drawable);
    }
}

package co.ujet.android.common.util;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import co.ujet.android.R;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.ui.util.DesignUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/DialogUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class DialogUtil {
    public static void a(String str, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (str != null) {
            AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "view.context");
            accessibilityUtil.overrideContentDescription(view, a(context) + " " + str);
        }
    }

    public static String a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.ujet_common_alert) + ".";
    }

    public static TextView a(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "title");
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setImportantForAccessibility(1);
        AccessibilityUtil.INSTANCE.overrideContentDescription(textView, a(context) + " " + str);
        textView.setGravity(8388627);
        textView.setTextAppearance(android.R.style.TextAppearance.Medium);
        textView.setPaddingRelative((int) DesignUtil.dpToPx(context, 16), (int) DesignUtil.dpToPx(context, 16), (int) DesignUtil.dpToPx(context, 16), (int) DesignUtil.dpToPx(context, 16));
        return textView;
    }

    public static void a(Window window) {
        if (window != null) {
            window.setTitle(" ");
        }
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView == null) {
            return;
        }
        decorView.setImportantForAccessibility(2);
    }
}

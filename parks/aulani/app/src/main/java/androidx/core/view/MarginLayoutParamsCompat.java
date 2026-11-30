package androidx.core.view;

import android.view.ViewGroup;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Deprecated
public final class MarginLayoutParamsCompat {
    @ReplaceWith(expression = "lp.getMarginStart()")
    @Deprecated
    public static int getMarginStart(ViewGroup.MarginLayoutParams r0) {
        return r0.getMarginStart();
    }

    @ReplaceWith(expression = "lp.getMarginEnd()")
    @Deprecated
    public static int getMarginEnd(ViewGroup.MarginLayoutParams r0) {
        return r0.getMarginEnd();
    }

    @ReplaceWith(expression = "lp.setMarginStart(marginStart)")
    @Deprecated
    public static void setMarginStart(ViewGroup.MarginLayoutParams r0, int r1) {
        r0.setMarginStart(r1);
    }

    @ReplaceWith(expression = "lp.setMarginEnd(marginEnd)")
    @Deprecated
    public static void setMarginEnd(ViewGroup.MarginLayoutParams r0, int r1) {
        r0.setMarginEnd(r1);
    }

    @ReplaceWith(expression = "lp.isMarginRelative()")
    @Deprecated
    public static boolean isMarginRelative(ViewGroup.MarginLayoutParams r0) {
        return r0.isMarginRelative();
    }

    @Deprecated
    public static int getLayoutDirection(ViewGroup.MarginLayoutParams r1) {
        int r2 = r1.getLayoutDirection();
        if (r2 != 0) goto L5;
        return r2;
    L5:
        if (r2 == 1) goto L9;
        return 0;
    L9:
        return r2;
    }

    @ReplaceWith(expression = "lp.setLayoutDirection(layoutDirection)")
    @Deprecated
    public static void setLayoutDirection(ViewGroup.MarginLayoutParams r0, int r1) {
        r0.setLayoutDirection(r1);
    }

    @ReplaceWith(expression = "lp.resolveLayoutDirection(layoutDirection)")
    @Deprecated
    public static void resolveLayoutDirection(ViewGroup.MarginLayoutParams r0, int r1) {
        r0.resolveLayoutDirection(r1);
    }

    private MarginLayoutParamsCompat() {
    }
}

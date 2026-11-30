package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ReplaceWith;
import androidx.core.R;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class ViewGroupCompat {
    private static final WindowInsets CONSUMED = null;
    public static final int LAYOUT_MODE_CLIP_BOUNDS = 0;
    public static final int LAYOUT_MODE_OPTICAL_BOUNDS = 1;
    static boolean sCompatInsetsDispatchInstalled;

    static class Api21Impl {
        private Api21Impl() {
        }

        static void setTransitionGroup(ViewGroup r0, boolean r1) {
            r0.setTransitionGroup(r1);
        }

        static boolean isTransitionGroup(ViewGroup r0) {
            return r0.isTransitionGroup();
        }

        static int getNestedScrollAxes(ViewGroup r0) {
            return r0.getNestedScrollAxes();
        }
    }

    public static void installCompatInsetsDispatch(View r0) {
    }

    static {
        CONSUMED = WindowInsetsCompat.CONSUMED.toWindowInsets();
        sCompatInsetsDispatchInstalled = false;
    }

    private ViewGroupCompat() {
    }

    @ReplaceWith(expression = "group.onRequestSendAccessibilityEvent(child, event)")
    @Deprecated
    public static boolean onRequestSendAccessibilityEvent(ViewGroup r0, View r1, AccessibilityEvent r2) {
        return r0.onRequestSendAccessibilityEvent(r1, r2);
    }

    @ReplaceWith(expression = "group.setMotionEventSplittingEnabled(split)")
    @Deprecated
    public static void setMotionEventSplittingEnabled(ViewGroup r0, boolean r1) {
        r0.setMotionEventSplittingEnabled(r1);
    }

    @ReplaceWith(expression = "group.getLayoutMode()")
    @Deprecated
    public static int getLayoutMode(ViewGroup r0) {
        return r0.getLayoutMode();
    }

    @ReplaceWith(expression = "group.setLayoutMode(mode)")
    @Deprecated
    public static void setLayoutMode(ViewGroup r0, int r1) {
        r0.setLayoutMode(r1);
    }

    public static void setTransitionGroup(ViewGroup r0, boolean r1) {
        Api21Impl.setTransitionGroup(r0, r1);
    }

    public static boolean isTransitionGroup(ViewGroup r0) {
        return Api21Impl.isTransitionGroup(r0);
    }

    public static int getNestedScrollAxes(ViewGroup r0) {
        return Api21Impl.getNestedScrollAxes(r0);
    }

    static /* synthetic */ WindowInsets lambda$installCompatInsetsDispatch$0(View r0, WindowInsets r1) {
        dispatchApplyWindowInsets(r0, r1);
        return CONSUMED;
    }

    static WindowInsets dispatchApplyWindowInsets(View r5, WindowInsets r6) {
        Object r0 = r5.getTag(R.id.tag_on_apply_window_listener);
        Object r1 = r5.getTag(R.id.tag_window_insets_animation_callback);
        if ((r0 instanceof View.OnApplyWindowInsetsListener) == false) goto L6;
        final View.OnApplyWindowInsetsListener r2 = (View.OnApplyWindowInsetsListener) r0;
    L9:
        final WindowInsets[] r3 = {CONSUMED};
        r5.setOnApplyWindowInsetsListener(new ViewGroupCompat$$ExternalSyntheticLambda0(r3, r2));
        r5.dispatchApplyWindowInsets(r6);
        Object r7 = r5.getTag(R.id.tag_compat_insets_dispatch);
        if ((r7 instanceof View.OnApplyWindowInsetsListener) == false) goto L12;
        r2 = (View.OnApplyWindowInsetsListener) r7;
    L12:
        r5.setOnApplyWindowInsetsListener(r2);
        WindowInsets r8 = r3[0];
        if (r8 != null) goto L15;
    L21:
        WindowInsets r9 = r3[0];
        if (r9 == null) goto L25;
        return r9;
    L25:
        return CONSUMED;
    L15:
        if (r8.isConsumed() == true) goto L21;
        if ((r5 instanceof ViewGroup) == false) goto L21;
        ViewGroup r10 = (ViewGroup) r5;
        int r11 = r10.getChildCount();
        int r4 = 0;
    L19:
        if (r4 >= r11) goto L21;
        dispatchApplyWindowInsets(r10.getChildAt(r4), r3[0]);
        r4 = r4 + 1;
        goto L19
    L6:
        if ((r1 instanceof View.OnApplyWindowInsetsListener) == false) goto L8;
        r2 = (View.OnApplyWindowInsetsListener) r1;
        goto L9
    L8:
        r2 = null;
        goto L9
    }

    static /* synthetic */ WindowInsets lambda$dispatchApplyWindowInsets$1(WindowInsets[] r0, View.OnApplyWindowInsetsListener r1, View r2, WindowInsets r3) {
        if (r1 == null) goto L4;
        WindowInsets r4 = r1.onApplyWindowInsets(r2, r3);
    L5:
        r0[0] = r4;
        return CONSUMED;
    L4:
        r4 = r2.onApplyWindowInsets(r3);
        goto L5
    }
}

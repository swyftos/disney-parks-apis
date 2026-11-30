package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ReplaceWith;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public final class ViewParentCompat {
    private static final String TAG = "ViewParentCompat";
    private static int[] sTempNestedScrollConsumed;

    static class Api21Impl {
        private Api21Impl() {
        }

        static boolean onStartNestedScroll(ViewParent r0, View r1, View r2, int r3) {
            return r0.onStartNestedScroll(r1, r2, r3);
        }

        static void onNestedScrollAccepted(ViewParent r0, View r1, View r2, int r3) {
            r0.onNestedScrollAccepted(r1, r2, r3);
        }

        static void onStopNestedScroll(ViewParent r0, View r1) {
            r0.onStopNestedScroll(r1);
        }

        static void onNestedScroll(ViewParent r0, View r1, int r2, int r3, int r4, int r5) {
            r0.onNestedScroll(r1, r2, r3, r4, r5);
        }

        static void onNestedPreScroll(ViewParent r0, View r1, int r2, int r3, int[] r4) {
            r0.onNestedPreScroll(r1, r2, r3, r4);
        }

        static boolean onNestedFling(ViewParent r0, View r1, float r2, float r3, boolean r4) {
            return r0.onNestedFling(r1, r2, r3, r4);
        }

        static boolean onNestedPreFling(ViewParent r0, View r1, float r2, float r3) {
            return r0.onNestedPreFling(r1, r2, r3);
        }
    }

    private ViewParentCompat() {
    }

    @ReplaceWith(expression = "parent.requestSendAccessibilityEvent(child, event)")
    @Deprecated
    public static boolean requestSendAccessibilityEvent(ViewParent r0, View r1, AccessibilityEvent r2) {
        return r0.requestSendAccessibilityEvent(r1, r2);
    }

    public static boolean onStartNestedScroll(ViewParent r1, View r2, View r3, int r4) {
        return onStartNestedScroll(r1, r2, r3, r4, 0);
    }

    public static void onNestedScrollAccepted(ViewParent r1, View r2, View r3, int r4) {
        onNestedScrollAccepted(r1, r2, r3, r4, 0);
    }

    public static void onStopNestedScroll(ViewParent r1, View r2) {
        onStopNestedScroll(r1, r2, 0);
    }

    public static void onNestedScroll(ViewParent r8, View r9, int r10, int r11, int r12, int r13) {
        onNestedScroll(r8, r9, r10, r11, r12, r13, 0, getTempNestedScrollConsumed());
    }

    public static void onNestedScroll(ViewParent r8, View r9, int r10, int r11, int r12, int r13, int r14) {
        onNestedScroll(r8, r9, r10, r11, r12, r13, r14, getTempNestedScrollConsumed());
    }

    public static void onNestedPreScroll(ViewParent r6, View r7, int r8, int r9, int[] r10) {
        onNestedPreScroll(r6, r7, r8, r9, r10, 0);
    }

    public static boolean onStartNestedScroll(ViewParent r1, View r2, View r3, int r4, int r5) {
        if ((r1 instanceof NestedScrollingParent2) == true) goto L5;
        if (r5 != 0) goto L15;
        return Api21Impl.onStartNestedScroll(r1, r2, r3, r4);
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r1 + " does not implement interface method onStartNestedScroll", e);
        return false;
    L15:
        return false;
    L5:
        return ((NestedScrollingParent2) r1).onStartNestedScroll(r2, r3, r4, r5);
    }

    public static void onNestedScrollAccepted(ViewParent r1, View r2, View r3, int r4, int r5) {
        if ((r1 instanceof NestedScrollingParent2) == false) goto L6;
        ((NestedScrollingParent2) r1).onNestedScrollAccepted(r2, r3, r4, r5);
        return;
    L6:
        if (r5 != 0) goto L14;
        Api21Impl.onNestedScrollAccepted(r1, r2, r3, r4);     // Catch: AbstractMethodError -> L9
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r1 + " does not implement interface method onNestedScrollAccepted", e);
        return;
    }

    public static void onStopNestedScroll(ViewParent r1, View r2, int r3) {
        if ((r1 instanceof NestedScrollingParent2) == false) goto L6;
        ((NestedScrollingParent2) r1).onStopNestedScroll(r2, r3);
        return;
    L6:
        if (r3 != 0) goto L14;
        Api21Impl.onStopNestedScroll(r1, r2);     // Catch: AbstractMethodError -> L9
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r1 + " does not implement interface method onStopNestedScroll", e);
        return;
    }

    public static void onNestedScroll(ViewParent r3, View r4, int r5, int r6, int r7, int r8, int r9, int[] r10) {
        if ((r3 instanceof NestedScrollingParent3) == false) goto L6;
        ((NestedScrollingParent3) r3).onNestedScroll(r4, r5, r6, r7, r8, r9, r10);
        return;
    L6:
        r10[0] = r10[0] + r7;
        r10[1] = r10[1] + r8;
        if ((r3 instanceof NestedScrollingParent2) == false) goto L10;
        ((NestedScrollingParent2) r3).onNestedScroll(r4, r5, r6, r7, r8, r9);
        return;
    L10:
        if (r9 == 0) goto L17;
        return;
    L17:
        Api21Impl.onNestedScroll(r3, r4, r5, r6, r7, r8);     // Catch: AbstractMethodError -> L14
        return;
    L14:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r3 + " does not implement interface method onNestedScroll", e);
    }

    public static void onNestedPreScroll(ViewParent r1, View r2, int r3, int r4, int[] r5, int r6) {
        if ((r1 instanceof NestedScrollingParent2) == false) goto L6;
        ((NestedScrollingParent2) r1).onNestedPreScroll(r2, r3, r4, r5, r6);
        return;
    L6:
        if (r6 != 0) goto L14;
        Api21Impl.onNestedPreScroll(r1, r2, r3, r4, r5);     // Catch: AbstractMethodError -> L9
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r1 + " does not implement interface method onNestedPreScroll", e);
        return;
    }

    public static boolean onNestedFling(ViewParent r0, View r1, float r2, float r3, boolean r4) {
        return Api21Impl.onNestedFling(r0, r1, r2, r3, r4);
    L4:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r0 + " does not implement interface method onNestedFling", e);
        return false;
    }

    public static boolean onNestedPreFling(ViewParent r0, View r1, float r2, float r3) {
        return Api21Impl.onNestedPreFling(r0, r1, r2, r3);
    L4:
        e = move-exception;
        Log.e(TAG, "ViewParent " + r0 + " does not implement interface method onNestedPreFling", e);
        return false;
    }

    @ReplaceWith(expression = "parent.notifySubtreeAccessibilityStateChanged(child, source, changeType)")
    @Deprecated
    public static void notifySubtreeAccessibilityStateChanged(ViewParent r0, View r1, View r2, int r3) {
        r0.notifySubtreeAccessibilityStateChanged(r1, r2, r3);
    }

    private static int[] getTempNestedScrollConsumed() {
        int[] r0 = sTempNestedScrollConsumed;
        if (r0 != null) goto L5;
        sTempNestedScrollConsumed = new int[2];
    L7:
        return sTempNestedScrollConsumed;
    L5:
        r0[0] = 0;
        r0[1] = 0;
        goto L7
    }
}

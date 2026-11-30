package com.disney.wdpro.photopasslib.ui.extentions;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.l1;
import androidx.core.view.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0002\u001a\u001a\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n\u001a\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f*\u0004\u0018\u00010\bH\u0000¨\u0006\r"}, d2 = {"getStatusBarHeight", "", "Landroid/content/Context;", "getNavigationBarHeight", "isNavigationBarVisible", "", "setAccessibilityRoleDescription", "", "Landroid/view/View;", "clazz", "Ljava/lang/Class;", "findSuitableParent", "Landroid/view/ViewGroup;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ViewKt {
    @Nullable
    public static final ViewGroup findSuitableParent(@Nullable View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (((FrameLayout) view).getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            Object parent = view != null ? view.getParent() : null;
            view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    public static final int getNavigationBarHeight(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (Build.VERSION.SDK_INT < 30) {
            int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return 0;
        }
        WindowMetrics currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        l1 l1VarF = l1.F(currentWindowMetrics.getWindowInsets());
        Intrinsics.checkNotNullExpressionValue(l1VarF, "toWindowInsetsCompat(...)");
        return l1VarF.g(l1.r.g()).d;
    }

    public static final int getStatusBarHeight(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (Build.VERSION.SDK_INT < 30) {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                return context.getResources().getDimensionPixelSize(identifier);
            }
            return 0;
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return 0;
        }
        WindowMetrics currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        l1 l1VarF = l1.F(currentWindowMetrics.getWindowInsets());
        Intrinsics.checkNotNullExpressionValue(l1VarF, "toWindowInsetsCompat(...)");
        return l1VarF.g(l1.r.h()).b;
    }

    public static final boolean isNavigationBarVisible(@NotNull Context context) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (Build.VERSION.SDK_INT >= 30) {
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                WindowMetrics currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                l1 l1VarF = l1.F(currentWindowMetrics.getWindowInsets());
                Intrinsics.checkNotNullExpressionValue(l1VarF, "toWindowInsetsCompat(...)");
                return l1VarF.g(l1.r.g()).d > 0;
            }
        } else {
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getRealMetrics(displayMetrics);
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics2);
                return displayMetrics.heightPixels - displayMetrics2.heightPixels > 0 || displayMetrics.widthPixels - displayMetrics2.widthPixels > 0;
            }
        }
        return false;
    }

    public static final void setAccessibilityRoleDescription(@NotNull View view, @NotNull final Class<? extends View> cls) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        r0.n0(view, new androidx.core.view.a() { // from class: com.disney.wdpro.photopasslib.ui.extentions.ViewKt.setAccessibilityRoleDescription.1
            public void onInitializeAccessibilityNodeInfo(View host, j info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.S0(cls.getSimpleName());
            }
        });
    }
}

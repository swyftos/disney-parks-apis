package com.go.disney.disneycruise.app.navigation;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemBarScrimExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a\u001c\u0010\u0006\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u001a$\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002\u001a\u0011\u0010\u000e\u001a\u0004\u0018\u00010\u0004*\u00020\u0002¢\u0006\u0002\u0010\u000f\u001a\n\u0010\u0010\u001a\u00020\u0001*\u00020\u0002\u001a\u0018\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0000\u001a\u0014\u0010\u0014\u001a\u00020\u0001*\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0004H\u0000\u001a\u001c\u0010\u0016\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002\u001a\u0014\u0010\u0019\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¨\u0006\u001a"}, d2 = {"applyEdgeToEdgeSystemBarScrims", "", "Landroid/app/Activity;", "statusBarColor", "", "navigationBarColor", "applyDialogSystemBarScrims", "Landroid/app/Dialog;", "Landroid/view/Window;", "sizeScrimsFromCurrentInsets", "decor", "Landroid/view/View;", "statusSpacer", "navSpacer", "getStatusBarScrimColor", "(Landroid/app/Activity;)Ljava/lang/Integer;", "applyBlackNavigationBarScrim", "applyStatusBarIconContrastForWindow", "window", "color", "updateScrimHeight", Constants.HEIGHT, "setLegacyWindowSystemBarColors", "statusColor", "navigationColor", "setLegacyNavigationBarColor", "dcl-commons_release"}, k = 2, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@JvmName(name = "SystemBarScrims")
public final class SystemBarScrims {
    public static final void applyEdgeToEdgeSystemBarScrims(Activity activity, int i, int i2) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        applyEdgeToEdgeSystemBarScrims(window, i, i2);
    }

    public static final void applyDialogSystemBarScrims(Dialog dialog, int i, int i2) {
        Intrinsics.checkNotNullParameter(dialog, "<this>");
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 36) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
        }
        applyEdgeToEdgeSystemBarScrims(window, i, i2);
    }

    public static final void applyEdgeToEdgeSystemBarScrims(Window window, int i, int i2) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        if (Build.VERSION.SDK_INT < 36) {
            setLegacyWindowSystemBarColors(window, i, i2);
            applyStatusBarIconContrastForWindow(window, i);
            return;
        }
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        final View viewFindViewById = viewGroup.findViewById(R$id.dcl_status_bar_scrim);
        if (viewFindViewById == null) {
            viewFindViewById = new View(context);
            viewFindViewById.setId(R$id.dcl_status_bar_scrim);
            viewFindViewById.setLayoutParams(new FrameLayout.LayoutParams(-1, 0, 48));
            viewGroup.addView(viewFindViewById);
        }
        viewFindViewById.setBackgroundColor(i);
        final View viewFindViewById2 = viewGroup.findViewById(R$id.dcl_navigation_bar_scrim);
        if (viewFindViewById2 == null) {
            viewFindViewById2 = new View(context);
            viewFindViewById2.setId(R$id.dcl_navigation_bar_scrim);
            viewFindViewById2.setLayoutParams(new FrameLayout.LayoutParams(-1, 0, 80));
            viewGroup.addView(viewFindViewById2);
        }
        viewFindViewById2.setBackgroundColor(i2);
        applyStatusBarIconContrastForWindow(window, i);
        ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new OnApplyWindowInsetsListener() { // from class: com.go.disney.disneycruise.app.navigation.SystemBarScrims$$ExternalSyntheticLambda0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SystemBarScrims.applyEdgeToEdgeSystemBarScrims$lambda$2(viewFindViewById, viewFindViewById2, view, windowInsetsCompat);
            }
        });
        sizeScrimsFromCurrentInsets(viewGroup, viewFindViewById, viewFindViewById2);
        ViewCompat.requestApplyInsets(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyEdgeToEdgeSystemBarScrims$lambda$2(View view, View view2, View view3, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view3, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        updateScrimHeight(view, insets.top);
        updateScrimHeight(view2, insets.bottom);
        return windowInsetsCompat;
    }

    private static final void sizeScrimsFromCurrentInsets(View view, View view2, View view3) {
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets == null) {
            return;
        }
        Insets insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        if (view2 != null) {
            updateScrimHeight(view2, insets.top);
        }
        if (view3 != null) {
            updateScrimHeight(view3, insets.bottom);
        }
    }

    public static final Integer getStatusBarScrimColor(Activity activity) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (Build.VERSION.SDK_INT >= 36) {
            View decorView = activity.getWindow().getDecorView();
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R$id.dcl_status_bar_scrim)) == null) {
                return null;
            }
            Drawable background = viewFindViewById.getBackground();
            ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
            if (colorDrawable == null) {
                return null;
            }
            return Integer.valueOf(colorDrawable.getColor());
        }
        return Integer.valueOf(activity.getWindow().getStatusBarColor());
    }

    public static final void applyBlackNavigationBarScrim(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        if (Build.VERSION.SDK_INT < 36) {
            Window window = activity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            setLegacyNavigationBarColor(window, -16777216);
            return;
        }
        View decorView = activity.getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null) {
            return;
        }
        Context context = viewGroup.getContext();
        final View viewFindViewById = viewGroup.findViewById(R$id.dcl_navigation_bar_scrim);
        if (viewFindViewById == null) {
            viewFindViewById = new View(context);
            viewFindViewById.setId(R$id.dcl_navigation_bar_scrim);
            viewFindViewById.setLayoutParams(new FrameLayout.LayoutParams(-1, 0, 80));
            viewGroup.addView(viewFindViewById);
        }
        viewFindViewById.setBackgroundColor(-16777216);
        final View viewFindViewById2 = viewGroup.findViewById(R$id.dcl_status_bar_scrim);
        ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new OnApplyWindowInsetsListener() { // from class: com.go.disney.disneycruise.app.navigation.SystemBarScrims$$ExternalSyntheticLambda1
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SystemBarScrims.applyBlackNavigationBarScrim$lambda$4(viewFindViewById2, viewFindViewById, view, windowInsetsCompat);
            }
        });
        sizeScrimsFromCurrentInsets(viewGroup, viewFindViewById2, viewFindViewById);
        ViewCompat.requestApplyInsets(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat applyBlackNavigationBarScrim$lambda$4(View view, View view2, View view3, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view3, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        if (view != null) {
            updateScrimHeight(view, insets.top);
        }
        updateScrimHeight(view2, insets.bottom);
        return windowInsetsCompat;
    }

    public static final void applyStatusBarIconContrastForWindow(Window window, int i) {
        Intrinsics.checkNotNullParameter(window, "window");
        if (Build.VERSION.SDK_INT >= 36 && Color.alpha(i) != 0) {
            WindowCompat.getInsetsController(window, window.getDecorView()).setAppearanceLightStatusBars((((((double) Color.red(i)) * 0.299d) + (((double) Color.green(i)) * 0.587d)) + (((double) Color.blue(i)) * 0.114d)) / 255.0d > 0.5d);
        }
    }

    public static final void updateScrimHeight(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.height != i) {
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
        }
    }

    private static final void setLegacyWindowSystemBarColors(Window window, int i, int i2) {
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i);
        window.setNavigationBarColor(i2);
    }

    private static final void setLegacyNavigationBarColor(Window window, int i) {
        window.addFlags(Integer.MIN_VALUE);
        window.setNavigationBarColor(i);
    }
}

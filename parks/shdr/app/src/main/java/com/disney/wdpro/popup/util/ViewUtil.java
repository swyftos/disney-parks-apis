package com.disney.wdpro.popup.util;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewGroupKt;
import com.disney.wdpro.support.bottombar.BottomNavigationTabLayout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ViewUtil {
    public static final ViewUtil INSTANCE = new ViewUtil();

    private ViewUtil() {
    }

    public final ViewGroup getContentView(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewFindViewById = ((ViewGroup) decorView).findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }

    public final int getPaddingBottom(ViewGroup viewGroup) {
        int paddingBottom;
        if (viewGroup == null) {
            return 0;
        }
        for (View view : ViewGroupKt.getChildren(viewGroup)) {
            if (view instanceof BottomNavigationTabLayout) {
                BottomNavigationTabLayout bottomNavigationTabLayout = (BottomNavigationTabLayout) view;
                if (bottomNavigationTabLayout.getVisibility() == 0) {
                    return bottomNavigationTabLayout.getHeight();
                }
            }
            if ((view instanceof ViewGroup) && (paddingBottom = INSTANCE.getPaddingBottom((ViewGroup) view)) > 0) {
                return paddingBottom;
            }
        }
        return 0;
    }

    public final void removeViewFromParent(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() instanceof ViewGroup) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
        }
    }
}

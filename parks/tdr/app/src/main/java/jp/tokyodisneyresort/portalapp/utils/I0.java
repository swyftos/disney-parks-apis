package jp.tokyodisneyresort.portalapp.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ViewUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u000b\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "translationY", "", "Landroid/view/View;", "views", "Lza/G;", "b", "(F[Landroid/view/View;)V", "", "hidden", "animated", "c", "(Landroid/view/View;ZZ)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class I0 {
    public static final void b(float f, View... views) {
        C1346t.f(views, "views");
        for (View view : views) {
            view.animate().translationY(f).setDuration(300L).setInterpolator(new DecelerateInterpolator());
        }
    }

    public static final void c(final View view, final boolean z, final boolean z2) {
        C1346t.f(view, "<this>");
        if (z && view.getHeight() == 0) {
            view.post(new Runnable() { // from class: jp.tokyodisneyresort.portalapp.utils.H0
                @Override // java.lang.Runnable
                public final void run() {
                    I0.f(z, view, z2);
                }
            });
        } else {
            d(z, view, z2);
        }
    }

    private static final void d(boolean z, View view, boolean z2) {
        float f;
        if (z) {
            int height = view.getHeight();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            f = height + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
        } else {
            f = 0.0f;
        }
        if (z2) {
            view.animate().translationY(f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            view.animate().cancel();
            view.setTranslationY(f);
        }
    }

    public static /* synthetic */ void e(View view, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        c(view, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(boolean z, View view, boolean z2) {
        d(z, view, z2);
    }
}

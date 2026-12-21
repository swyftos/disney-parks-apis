package jp.tokyodisneyresort.portalapp.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ViewUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\"\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u000b\u001a\u00020\u0005*\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "translationY", "", "Landroid/view/View;", "views", "Lza/G;", "b", "(F[Landroid/view/View;)V", "", "hidden", "animated", "c", "(Landroid/view/View;ZZ)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class K0 {
    public static final void b(float f10, View... views) {
        C4448t.f(views, "views");
        for (View view : views) {
            view.animate().translationY(f10).setDuration(300L).setInterpolator(new DecelerateInterpolator());
        }
    }

    public static final void c(final View view, final boolean z10, final boolean z11) {
        C4448t.f(view, "<this>");
        if (z10 && view.getHeight() == 0) {
            view.post(new Runnable() { // from class: jp.tokyodisneyresort.portalapp.utils.J0
                @Override // java.lang.Runnable
                public final void run() {
                    K0.f(z10, view, z11);
                }
            });
        } else {
            d(z10, view, z11);
        }
    }

    private static final void d(boolean z10, View view, boolean z11) {
        float f10;
        if (z10) {
            int height = view.getHeight();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            f10 = height + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0);
        } else {
            f10 = 0.0f;
        }
        if (z11) {
            view.animate().translationY(f10).setDuration(300L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            view.animate().cancel();
            view.setTranslationY(f10);
        }
    }

    public static /* synthetic */ void e(View view, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        c(view, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(boolean z10, View view, boolean z11) {
        d(z10, view, z11);
    }
}

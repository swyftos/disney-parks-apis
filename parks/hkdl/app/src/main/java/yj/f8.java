package yj;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f8 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ s7 a;

    public f8(s7 s7Var) {
        this.a = s7Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iHeight;
        int iWidth;
        s7 s7Var = this.a;
        View rootView = s7Var.a().getRootView();
        if (rootView != null) {
            Rect rect = new Rect();
            rootView.getWindowVisibleDisplayFrame(rect);
            iHeight = rect.height();
            iWidth = rect.width();
        } else {
            iHeight = 0;
            iWidth = 0;
        }
        if (s7Var.j == 0 || s7Var.k == 0) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            s7Var.c.getDefaultDisplay().getMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            iWidth = displayMetrics.widthPixels;
            iHeight = i;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(iHeight), Integer.valueOf(iWidth));
        this.a.j = ((Number) pair.getFirst()).intValue();
        this.a.k = ((Number) pair.getSecond()).intValue();
        ViewTreeObserver viewTreeObserver = this.a.a().getViewTreeObserver();
        Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "fabLayout.viewTreeObserver");
        viewTreeObserver.removeOnGlobalLayoutListener(this);
    }
}

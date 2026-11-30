package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c implements s9.a {
    public final ComposeView composeRecommendArrivalWindow;
    private final ConstraintLayout rootView;

    private c(ConstraintLayout constraintLayout, ComposeView composeView) {
        this.rootView = constraintLayout;
        this.composeRecommendArrivalWindow = composeView;
    }

    public static c a(View view) {
        int i = rx.f.composeRecommendArrivalWindow;
        ComposeView composeViewA = s9.b.a(view, i);
        if (composeViewA != null) {
            return new c((ConstraintLayout) view, composeViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static c c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static c d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.mobile_order_recommend_aw_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

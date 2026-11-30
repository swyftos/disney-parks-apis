package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements s9.a {
    public final View oppDineMenuTabBottomBlueLine;
    public final LottieAnimationView oppDineMenuTabIcon;
    public final TextView oppDineMenuTabTitle;
    private final ConstraintLayout rootView;

    private g(ConstraintLayout constraintLayout, View view, LottieAnimationView lottieAnimationView, TextView textView) {
        this.rootView = constraintLayout;
        this.oppDineMenuTabBottomBlueLine = view;
        this.oppDineMenuTabIcon = lottieAnimationView;
        this.oppDineMenuTabTitle = textView;
    }

    public static g a(View view) {
        LottieAnimationView lottieAnimationViewA;
        int i = rx.f.opp_dine_menu_tab_bottom_blue_line;
        View viewA = s9.b.a(view, i);
        if (viewA != null && (lottieAnimationViewA = s9.b.a(view, (i = rx.f.opp_dine_menu_tab_icon))) != null) {
            i = rx.f.opp_dine_menu_tab_title;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                return new g((ConstraintLayout) view, viewA, lottieAnimationViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_menu_tab_view, viewGroup, false);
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

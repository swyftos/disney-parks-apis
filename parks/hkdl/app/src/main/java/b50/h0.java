package b50;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class h0 implements s9.a {
    public final View menuTabBottomSelectionLine;
    public final LottieAnimationView menuTabIcon;
    public final TextView menuTabTitle;
    private final ConstraintLayout rootView;

    private h0(ConstraintLayout constraintLayout, View view, LottieAnimationView lottieAnimationView, TextView textView) {
        this.rootView = constraintLayout;
        this.menuTabBottomSelectionLine = view;
        this.menuTabIcon = lottieAnimationView;
        this.menuTabTitle = textView;
    }

    public static h0 a(View view) {
        LottieAnimationView lottieAnimationViewA;
        int i = b40.f.menu_tab_bottom_selection_line;
        View viewA = s9.b.a(view, i);
        if (viewA != null && (lottieAnimationViewA = s9.b.a(view, (i = b40.f.menu_tab_icon))) != null) {
            i = b40.f.menu_tab_title;
            TextView textView = (TextView) s9.b.a(view, i);
            if (textView != null) {
                return new h0((ConstraintLayout) view, viewA, lottieAnimationViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static h0 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(b40.h.tab_menu_item_view, viewGroup, false);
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

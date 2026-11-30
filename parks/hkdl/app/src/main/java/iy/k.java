package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k implements s9.a {
    public final TextView oppDinePickUpDetailContent;
    public final TextView oppDinePickUpDetailTitle;
    private final ConstraintLayout rootView;

    private k(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.oppDinePickUpDetailContent = textView;
        this.oppDinePickUpDetailTitle = textView2;
    }

    public static k a(View view) {
        int i = rx.f.opp_dine_pick_up_detail_content;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            i = rx.f.opp_dine_pick_up_detail_title;
            TextView textView2 = (TextView) s9.b.a(view, i);
            if (textView2 != null) {
                return new k((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static k c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_order_detail_pick_up_detail_single, viewGroup, false);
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

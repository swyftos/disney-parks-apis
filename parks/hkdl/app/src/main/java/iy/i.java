package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class i implements s9.a {
    public final TextView oppDineMyOrdersHeaderText;
    private final LinearLayout rootView;

    private i(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.oppDineMyOrdersHeaderText = textView;
    }

    public static i a(View view) {
        int i = rx.f.opp_dine_my_orders_header_text;
        TextView textView = (TextView) s9.b.a(view, i);
        if (textView != null) {
            return new i((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static i c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_my_orders_list_card_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.rootView;
    }
}

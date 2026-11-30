package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class l implements s9.a {
    public final a mobileOrderMyOrdersNewOrderButton;
    public final TextView orderListEmptyIconTextView;
    public final TextView orderListEmptyTitleTextView;
    private final LinearLayout rootView;

    private l(LinearLayout linearLayout, a aVar, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.mobileOrderMyOrdersNewOrderButton = aVar;
        this.orderListEmptyIconTextView = textView;
        this.orderListEmptyTitleTextView = textView2;
    }

    public static l a(View view) {
        int i = rx.f.mobile_order_my_orders_new_order_button;
        View viewA = s9.b.a(view, i);
        if (viewA != null) {
            a aVarA = a.a(viewA);
            int i2 = rx.f.order_list_empty_icon_text_view;
            TextView textView = (TextView) s9.b.a(view, i2);
            if (textView != null) {
                i2 = rx.f.order_list_empty_title_text_view;
                TextView textView2 = (TextView) s9.b.a(view, i2);
                if (textView2 != null) {
                    return new l((LinearLayout) view, aVarA, textView, textView2);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static l c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_orders_list_empty_state, viewGroup, false);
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

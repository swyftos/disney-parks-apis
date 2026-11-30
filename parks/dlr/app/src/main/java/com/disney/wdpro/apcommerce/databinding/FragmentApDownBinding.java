package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentApDownBinding implements a {
    public final FrameLayout btnGoToUrl;
    public final TextView btnGoToUrlText;
    public final TextView buyTicketsMessage;
    public final TextView iconAlert;
    private final LinearLayout rootView;
    public final TextView ticketSalesDownMessage;

    private FragmentApDownBinding(LinearLayout linearLayout, FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.btnGoToUrl = frameLayout;
        this.btnGoToUrlText = textView;
        this.buyTicketsMessage = textView2;
        this.iconAlert = textView3;
        this.ticketSalesDownMessage = textView4;
    }

    public static FragmentApDownBinding bind(View view) {
        int i = R.id.btn_go_to_url;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.btn_go_to_url_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.buy_tickets_message;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.icon_alert;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.ticket_sales_down_message;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            return new FragmentApDownBinding((LinearLayout) view, frameLayout, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentApDownBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApDownBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_down, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

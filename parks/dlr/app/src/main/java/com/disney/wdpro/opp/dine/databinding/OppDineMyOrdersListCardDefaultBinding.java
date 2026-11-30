package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMyOrdersListCardDefaultBinding implements a {
    public final CardView oppDineMyOrdersCard;
    public final TextView oppDineMyOrdersCutlery;
    public final TextView oppDineMyOrdersDate;
    public final TextView orderListCardHeader;
    private final CardView rootView;

    private OppDineMyOrdersListCardDefaultBinding(CardView cardView, CardView cardView2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.oppDineMyOrdersCard = cardView2;
        this.oppDineMyOrdersCutlery = textView;
        this.oppDineMyOrdersDate = textView2;
        this.orderListCardHeader = textView3;
    }

    public static OppDineMyOrdersListCardDefaultBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.opp_dine_my_orders_cutlery;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_my_orders_date;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.order_list_card_header;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new OppDineMyOrdersListCardDefaultBinding(cardView, cardView, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMyOrdersListCardDefaultBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMyOrdersListCardDefaultBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_my_orders_list_card_default, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}

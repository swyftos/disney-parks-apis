package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class SelectNextParkItemBinding implements a {
    public final TextView nextParkIcon;
    public final TextView nextParkLabel;
    private final CardView rootView;
    public final CardView selectNextParkCardview;
    public final LinearLayout selectNextParkContainer;

    private SelectNextParkItemBinding(CardView cardView, TextView textView, TextView textView2, CardView cardView2, LinearLayout linearLayout) {
        this.rootView = cardView;
        this.nextParkIcon = textView;
        this.nextParkLabel = textView2;
        this.selectNextParkCardview = cardView2;
        this.selectNextParkContainer = linearLayout;
    }

    public static SelectNextParkItemBinding bind(View view) {
        int i = R.id.next_park_icon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.next_park_label;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                CardView cardView = (CardView) view;
                i = R.id.select_next_park_container;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    return new SelectNextParkItemBinding(cardView, textView, textView2, cardView, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SelectNextParkItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectNextParkItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.select_next_park_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}

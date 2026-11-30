package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.recommender.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class SelectParkRvItemBinding implements a {
    private final CardView rootView;
    public final CardView selectParkCardview;

    private SelectParkRvItemBinding(CardView cardView, CardView cardView2) {
        this.rootView = cardView;
        this.selectParkCardview = cardView2;
    }

    public static SelectParkRvItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CardView cardView = (CardView) view;
        return new SelectParkRvItemBinding(cardView, cardView);
    }

    public static SelectParkRvItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectParkRvItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.select_park_rv_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}

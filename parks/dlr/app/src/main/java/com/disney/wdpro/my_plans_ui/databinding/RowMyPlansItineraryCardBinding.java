package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class RowMyPlansItineraryCardBinding implements a {
    public final CardView cardViewMyPlans;
    private final CardView rootView;

    private RowMyPlansItineraryCardBinding(CardView cardView, CardView cardView2) {
        this.rootView = cardView;
        this.cardViewMyPlans = cardView2;
    }

    public static RowMyPlansItineraryCardBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        CardView cardView = (CardView) view;
        return new RowMyPlansItineraryCardBinding(cardView, cardView);
    }

    public static RowMyPlansItineraryCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RowMyPlansItineraryCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.row_my_plans_itinerary_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}

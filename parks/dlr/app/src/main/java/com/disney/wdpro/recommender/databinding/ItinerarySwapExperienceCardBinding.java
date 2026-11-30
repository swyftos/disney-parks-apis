package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItinerarySwapExperienceCardBinding implements a {
    public final CardView cardViewSwapExperiences;
    public final ItineraryItemCardDetailBinding includes;
    public final FrameLayout recItemLottieLoader;
    private final CardView rootView;

    private ItinerarySwapExperienceCardBinding(CardView cardView, CardView cardView2, ItineraryItemCardDetailBinding itineraryItemCardDetailBinding, FrameLayout frameLayout) {
        this.rootView = cardView;
        this.cardViewSwapExperiences = cardView2;
        this.includes = itineraryItemCardDetailBinding;
        this.recItemLottieLoader = frameLayout;
    }

    public static ItinerarySwapExperienceCardBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.includes;
        View viewA = b.a(view, i);
        if (viewA != null) {
            ItineraryItemCardDetailBinding itineraryItemCardDetailBindingBind = ItineraryItemCardDetailBinding.bind(viewA);
            int i2 = R.id.rec_item_lottie_loader;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i2);
            if (frameLayout != null) {
                return new ItinerarySwapExperienceCardBinding(cardView, cardView, itineraryItemCardDetailBindingBind, frameLayout);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItinerarySwapExperienceCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItinerarySwapExperienceCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_swap_experience_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}

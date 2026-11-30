package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.widget.CarouselPageIndicator;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class AlternateItineraryItemCarouselBinding implements a {
    public final CarouselPageIndicator alternateItineraryOptionsIndicator;
    public final RecyclerView itineraryItemsOptionsRv;
    private final ConstraintLayout rootView;

    private AlternateItineraryItemCarouselBinding(ConstraintLayout constraintLayout, CarouselPageIndicator carouselPageIndicator, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.alternateItineraryOptionsIndicator = carouselPageIndicator;
        this.itineraryItemsOptionsRv = recyclerView;
    }

    public static AlternateItineraryItemCarouselBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.alternate_itinerary_options_indicator;
        CarouselPageIndicator carouselPageIndicatorA = b.a(view, i);
        if (carouselPageIndicatorA == null || (recyclerViewA = b.a(view, (i = R.id.itinerary_items_options_rv))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new AlternateItineraryItemCarouselBinding((ConstraintLayout) view, carouselPageIndicatorA, recyclerViewA);
    }

    public static AlternateItineraryItemCarouselBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AlternateItineraryItemCarouselBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.alternate_itinerary_item_carousel, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

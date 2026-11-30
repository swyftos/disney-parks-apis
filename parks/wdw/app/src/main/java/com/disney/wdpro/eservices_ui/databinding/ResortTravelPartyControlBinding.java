package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortTravelPartyControlBinding implements a {
    private final ConstraintLayout rootView;
    public final RecyclerView travelPartyCarousel;
    public final ConstraintLayout travelPartyLayout;
    public final TextSwitcher travelPartyTitleSwitcher;

    private ResortTravelPartyControlBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout2, TextSwitcher textSwitcher) {
        this.rootView = constraintLayout;
        this.travelPartyCarousel = recyclerView;
        this.travelPartyLayout = constraintLayout2;
        this.travelPartyTitleSwitcher = textSwitcher;
    }

    public static ResortTravelPartyControlBinding bind(View view) {
        int i = R.id.travel_party_carousel;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.travel_party_title_switcher;
            TextSwitcher textSwitcher = (TextSwitcher) b.a(view, i2);
            if (textSwitcher != null) {
                return new ResortTravelPartyControlBinding(constraintLayout, recyclerViewA, constraintLayout, textSwitcher);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ResortTravelPartyControlBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortTravelPartyControlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_travel_party_control, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

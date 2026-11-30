package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;

/* JADX INFO: loaded from: classes36.dex */
public final class ResortTravelPartyContainerBinding implements a {
    private final LinearLayout rootView;
    public final LinearLayout travelPartyLayoutParent;

    private ResortTravelPartyContainerBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.travelPartyLayoutParent = linearLayout2;
    }

    public static ResortTravelPartyContainerBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new ResortTravelPartyContainerBinding(linearLayout, linearLayout);
    }

    public static ResortTravelPartyContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ResortTravelPartyContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.resort_travel_party_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

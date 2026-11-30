package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRestaurantItemBinding implements a {
    public final ImageView imageRestaurant;
    private final RelativeLayout rootView;
    public final TextView textRestaurantName;
    public final RelativeLayout viewFacilityContainer;

    private OppDineRestaurantItemBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.imageRestaurant = imageView;
        this.textRestaurantName = textView;
        this.viewFacilityContainer = relativeLayout2;
    }

    public static OppDineRestaurantItemBinding bind(View view) {
        int i = R.id.image_restaurant;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.text_restaurant_name;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                return new OppDineRestaurantItemBinding(relativeLayout, imageView, textView, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRestaurantItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurant_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

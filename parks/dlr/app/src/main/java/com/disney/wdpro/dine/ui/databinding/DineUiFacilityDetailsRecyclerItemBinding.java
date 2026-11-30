package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiFacilityDetailsRecyclerItemBinding implements a {
    public final TextView defaultImage;
    public final RelativeLayout facilityDetailsItemContainer;
    public final FrameLayout imageContainer;
    public final ImageView ivDineReservationConflictImage;
    public final ImageView ivDineReservationImage;
    private final RelativeLayout rootView;
    public final TextView tvDineRestaurantLocationLand;
    public final TextView tvDineRestaurantLocationPark;
    public final TextView tvDineSearchResultRestaurantOrPackageName;

    private DineUiFacilityDetailsRecyclerItemBinding(RelativeLayout relativeLayout, TextView textView, RelativeLayout relativeLayout2, FrameLayout frameLayout, ImageView imageView, ImageView imageView2, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = relativeLayout;
        this.defaultImage = textView;
        this.facilityDetailsItemContainer = relativeLayout2;
        this.imageContainer = frameLayout;
        this.ivDineReservationConflictImage = imageView;
        this.ivDineReservationImage = imageView2;
        this.tvDineRestaurantLocationLand = textView2;
        this.tvDineRestaurantLocationPark = textView3;
        this.tvDineSearchResultRestaurantOrPackageName = textView4;
    }

    public static DineUiFacilityDetailsRecyclerItemBinding bind(View view) {
        int i = R.id.defaultImage;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R.id.image_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.iv_dine_reservation_conflict_image;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.iv_dine_reservation_image;
                    ImageView imageView2 = (ImageView) b.a(view, i);
                    if (imageView2 != null) {
                        i = R.id.tv_dine_restaurant_location_land;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.tv_dine_restaurant_location_park;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.tv_dine_search_result_restaurant_or_package_name;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    return new DineUiFacilityDetailsRecyclerItemBinding(relativeLayout, textView, relativeLayout, frameLayout, imageView, imageView2, textView2, textView3, textView4);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiFacilityDetailsRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiFacilityDetailsRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_facility_details_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

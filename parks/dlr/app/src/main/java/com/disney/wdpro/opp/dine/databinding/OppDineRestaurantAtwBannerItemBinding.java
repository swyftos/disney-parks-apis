package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineRestaurantAtwBannerItemBinding implements a {
    public final ImageView restaurantAtwBannerCloseIv;
    public final ImageView restaurantAtwBannerForkknifeIv;
    public final TextView restaurantAtwBannerMessage;
    public final TextView restaurantAtwBannerPeptasiaIcon;
    public final TextView restaurantAtwBannerTitle;
    private final ConstraintLayout rootView;

    private OppDineRestaurantAtwBannerItemBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.restaurantAtwBannerCloseIv = imageView;
        this.restaurantAtwBannerForkknifeIv = imageView2;
        this.restaurantAtwBannerMessage = textView;
        this.restaurantAtwBannerPeptasiaIcon = textView2;
        this.restaurantAtwBannerTitle = textView3;
    }

    public static OppDineRestaurantAtwBannerItemBinding bind(View view) {
        int i = R.id.restaurant_atw_banner_close_iv;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.restaurant_atw_banner_forkknife_iv;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.restaurant_atw_banner_message;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.restaurant_atw_banner_peptasia_icon;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.restaurant_atw_banner_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new OppDineRestaurantAtwBannerItemBinding((ConstraintLayout) view, imageView, imageView2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineRestaurantAtwBannerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineRestaurantAtwBannerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_restaurant_atw_banner_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

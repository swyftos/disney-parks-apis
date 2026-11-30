package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.animations.MobileOrderProgressBar;
import com.disney.wdpro.opp.dine.animations.MobileOrderStatusIllustration;
import com.disney.wdpro.opp.dine.ui.widget.OrderDetailPickUpInfoSingleView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailStatusViewBinding implements a {
    public final TextView oppDineArrivalWindowOrderStatus;
    public final TextView oppDineOrderArriveBefore;
    public final FrameLayout oppDineOrderStatusIllustrationContainer;
    public final MobileOrderStatusIllustration oppDineOrderStatusLottieAnimation;
    public final OrderDetailPickUpInfoSingleView oppDineOrderStatusPickUpDetailsOrderNumber;
    public final OppDineOrderDetailPickUpDetailsWithLocationBinding oppDineOrderStatusPickUpDetailsWithLocation;
    public final MobileOrderProgressBar oppDineOrderStatusProgressBar;
    public final TextView oppDineOrderStatusTextView;
    public final TextView oppDineOrderStatusTitleView;
    public final ImageView oppDineWasabiStaticIllustration;
    private final LinearLayout rootView;

    private OppDineOrderDetailStatusViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, FrameLayout frameLayout, MobileOrderStatusIllustration mobileOrderStatusIllustration, OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleView, OppDineOrderDetailPickUpDetailsWithLocationBinding oppDineOrderDetailPickUpDetailsWithLocationBinding, MobileOrderProgressBar mobileOrderProgressBar, TextView textView3, TextView textView4, ImageView imageView) {
        this.rootView = linearLayout;
        this.oppDineArrivalWindowOrderStatus = textView;
        this.oppDineOrderArriveBefore = textView2;
        this.oppDineOrderStatusIllustrationContainer = frameLayout;
        this.oppDineOrderStatusLottieAnimation = mobileOrderStatusIllustration;
        this.oppDineOrderStatusPickUpDetailsOrderNumber = orderDetailPickUpInfoSingleView;
        this.oppDineOrderStatusPickUpDetailsWithLocation = oppDineOrderDetailPickUpDetailsWithLocationBinding;
        this.oppDineOrderStatusProgressBar = mobileOrderProgressBar;
        this.oppDineOrderStatusTextView = textView3;
        this.oppDineOrderStatusTitleView = textView4;
        this.oppDineWasabiStaticIllustration = imageView;
    }

    public static OppDineOrderDetailStatusViewBinding bind(View view) {
        OrderDetailPickUpInfoSingleView orderDetailPickUpInfoSingleViewA;
        View viewA;
        int i = R.id.opp_dine_arrival_window_order_status;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.opp_dine_order_arrive_before;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.opp_dine_order_status_illustration_container;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null) {
                    i = R.id.opp_dine_order_status_lottie_animation;
                    MobileOrderStatusIllustration mobileOrderStatusIllustration = (MobileOrderStatusIllustration) b.a(view, i);
                    if (mobileOrderStatusIllustration != null && (orderDetailPickUpInfoSingleViewA = b.a(view, (i = R.id.opp_dine_order_status_pick_up_details_order_number))) != null && (viewA = b.a(view, (i = R.id.opp_dine_order_status_pick_up_details_with_location))) != null) {
                        OppDineOrderDetailPickUpDetailsWithLocationBinding oppDineOrderDetailPickUpDetailsWithLocationBindingBind = OppDineOrderDetailPickUpDetailsWithLocationBinding.bind(viewA);
                        i = R.id.opp_dine_order_status_progress_bar;
                        MobileOrderProgressBar mobileOrderProgressBar = (MobileOrderProgressBar) b.a(view, i);
                        if (mobileOrderProgressBar != null) {
                            i = R.id.opp_dine_order_status_text_view;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.opp_dine_order_status_title_view;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.opp_dine_wasabi_static_illustration;
                                    ImageView imageView = (ImageView) b.a(view, i);
                                    if (imageView != null) {
                                        return new OppDineOrderDetailStatusViewBinding((LinearLayout) view, textView, textView2, frameLayout, mobileOrderStatusIllustration, orderDetailPickUpInfoSingleViewA, oppDineOrderDetailPickUpDetailsWithLocationBindingBind, mobileOrderProgressBar, textView3, textView4, imageView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailStatusViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailStatusViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_status_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

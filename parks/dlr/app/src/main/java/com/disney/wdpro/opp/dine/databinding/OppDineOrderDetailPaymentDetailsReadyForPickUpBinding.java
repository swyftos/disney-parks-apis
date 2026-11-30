package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineOrderDetailPaymentDetailsReadyForPickUpBinding implements a {
    public final ImageView oppDineCcImage;
    public final ConstraintLayout oppDineCcPaymentInfoLayout;
    public final TextView oppDineCcTxt;
    public final TextView oppDineOrderDate;
    public final LinearLayout oppDinePaymentContainer;
    public final TextView oppDinePaymentDetailViewTitle;
    public final LinearLayout oppDineSvcPaymentInfoLayout;
    private final LinearLayout rootView;

    private OppDineOrderDetailPaymentDetailsReadyForPickUpBinding(LinearLayout linearLayout, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.oppDineCcImage = imageView;
        this.oppDineCcPaymentInfoLayout = constraintLayout;
        this.oppDineCcTxt = textView;
        this.oppDineOrderDate = textView2;
        this.oppDinePaymentContainer = linearLayout2;
        this.oppDinePaymentDetailViewTitle = textView3;
        this.oppDineSvcPaymentInfoLayout = linearLayout3;
    }

    public static OppDineOrderDetailPaymentDetailsReadyForPickUpBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        int i = R.id.opp_dine_cc_image;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null && (constraintLayoutA = b.a(view, (i = R.id.opp_dine_cc_payment_info_layout))) != null) {
            i = R.id.opp_dine_cc_txt;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.opp_dine_order_date;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = R.id.opp_dine_payment_detail_view_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.opp_dine_svc_payment_info_layout;
                        LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                        if (linearLayout2 != null) {
                            return new OppDineOrderDetailPaymentDetailsReadyForPickUpBinding(linearLayout, imageView, constraintLayoutA, textView, textView2, linearLayout, textView3, linearLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineOrderDetailPaymentDetailsReadyForPickUpBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineOrderDetailPaymentDetailsReadyForPickUpBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_order_detail_payment_details_ready_for_pick_up, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

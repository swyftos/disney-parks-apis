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
public final class OppDineSvcItemReadyForPickUpLayoutBinding implements a {
    public final ImageView oppDineSvcImage;
    public final TextView oppDineSvcLabel;
    public final TextView oppDineSvcNumber;
    private final ConstraintLayout rootView;

    private OppDineSvcItemReadyForPickUpLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.oppDineSvcImage = imageView;
        this.oppDineSvcLabel = textView;
        this.oppDineSvcNumber = textView2;
    }

    public static OppDineSvcItemReadyForPickUpLayoutBinding bind(View view) {
        int i = R.id.opp_dine_svc_image;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.opp_dine_svc_label;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.opp_dine_svc_number;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OppDineSvcItemReadyForPickUpLayoutBinding((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineSvcItemReadyForPickUpLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineSvcItemReadyForPickUpLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_svc_item_ready_for_pick_up_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.images.views.scaling.MAProportionalScalingImageView;
import com.disney.wdpro.mmdp.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpItemChangeDesignCardBinding implements a {
    public final ConstraintLayout designContainer;
    public final MAProportionalScalingImageView guestPassDesign;
    private final ConstraintLayout rootView;
    public final CardView roundingContainer;

    private MmdpItemChangeDesignCardBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, MAProportionalScalingImageView mAProportionalScalingImageView, CardView cardView) {
        this.rootView = constraintLayout;
        this.designContainer = constraintLayout2;
        this.guestPassDesign = mAProportionalScalingImageView;
        this.roundingContainer = cardView;
    }

    public static MmdpItemChangeDesignCardBinding bind(View view) {
        CardView cardViewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.guestPassDesign;
        MAProportionalScalingImageView mAProportionalScalingImageViewA = b.a(view, i);
        if (mAProportionalScalingImageViewA == null || (cardViewA = b.a(view, (i = R.id.roundingContainer))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MmdpItemChangeDesignCardBinding(constraintLayout, constraintLayout, mAProportionalScalingImageViewA, cardViewA);
    }

    public static MmdpItemChangeDesignCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemChangeDesignCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_change_design_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

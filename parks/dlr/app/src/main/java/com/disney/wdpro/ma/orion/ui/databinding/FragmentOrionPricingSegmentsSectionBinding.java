package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionPricingSegmentsSectionBinding implements a {
    public final MAHyperionButton btnPurchase;
    public final ConstraintLayout pricingSegmentsSectionContainer;
    public final Flow pricingSegmentsSectionFlow;
    private final ConstraintLayout rootView;
    public final RecyclerView rvPartyMembers;
    public final Space space;
    public final TextView tvTitle;

    private FragmentOrionPricingSegmentsSectionBinding(ConstraintLayout constraintLayout, MAHyperionButton mAHyperionButton, ConstraintLayout constraintLayout2, Flow flow, RecyclerView recyclerView, Space space, TextView textView) {
        this.rootView = constraintLayout;
        this.btnPurchase = mAHyperionButton;
        this.pricingSegmentsSectionContainer = constraintLayout2;
        this.pricingSegmentsSectionFlow = flow;
        this.rvPartyMembers = recyclerView;
        this.space = space;
        this.tvTitle = textView;
    }

    public static FragmentOrionPricingSegmentsSectionBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.btn_purchase;
        MAHyperionButton mAHyperionButtonA = b.a(view, i);
        if (mAHyperionButtonA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.pricing_segments_section_flow;
            Flow flowA = b.a(view, i);
            if (flowA != null && (recyclerViewA = b.a(view, (i = R.id.rv_party_members))) != null) {
                i = R.id.space;
                Space space = (Space) b.a(view, i);
                if (space != null) {
                    i = R.id.tv_title;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new FragmentOrionPricingSegmentsSectionBinding(constraintLayout, mAHyperionButtonA, constraintLayout, flowA, recyclerViewA, space, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionPricingSegmentsSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionPricingSegmentsSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_pricing_segments_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

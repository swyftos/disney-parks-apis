package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.FinderPriceView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailPromotionServiceListItemBinding implements ViewBinding {
    public final ConstraintLayout dapSubItemView;
    public final View dividerView;
    public final MaterialTextView dpaHintText;
    public final MaterialTextView dpaTagText;
    public final LinearLayoutCompat finderPriceLayout;
    public final FinderPriceView finderPriceView;
    public final Guideline gBottom;
    private final ConstraintLayout rootView;

    private FinderDetailPromotionServiceListItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, MaterialTextView materialTextView, MaterialTextView materialTextView2, LinearLayoutCompat linearLayoutCompat, FinderPriceView finderPriceView, Guideline guideline) {
        this.rootView = constraintLayout;
        this.dapSubItemView = constraintLayout2;
        this.dividerView = view;
        this.dpaHintText = materialTextView;
        this.dpaTagText = materialTextView2;
        this.finderPriceLayout = linearLayoutCompat;
        this.finderPriceView = finderPriceView;
        this.gBottom = guideline;
    }

    public static FinderDetailPromotionServiceListItemBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.dividerView;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.dpaHintText;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.dpaTagText;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, R.id.finderPriceLayout);
                    i = R.id.finderPriceView;
                    FinderPriceView finderPriceView = (FinderPriceView) ViewBindings.findChildViewById(view, i);
                    if (finderPriceView != null) {
                        i = R.id.g_bottom;
                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                        if (guideline != null) {
                            return new FinderDetailPromotionServiceListItemBinding(constraintLayout, constraintLayout, viewFindChildViewById, materialTextView, materialTextView2, linearLayoutCompat, finderPriceView, guideline);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailPromotionServiceListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailPromotionServiceListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_promotion_service_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

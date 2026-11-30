package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderitemRowFacetShowtimesBinding implements ViewBinding {
    public final LinearLayout finderDetailNextFacet;
    public final MaterialTextView finderDetailNextFacetHeading;
    public final MaterialTextView finderDetailNextFacetText;
    public final MaterialTextView finderitemRowDisneyFastpass;
    public final MaterialTextView finderitemRowFacetHeader;
    public final MaterialTextView finderitemRowFacetValue;
    private final LinearLayout rootView;

    private FinderitemRowFacetShowtimesBinding(LinearLayout linearLayout, LinearLayout linearLayout2, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, MaterialTextView materialTextView5) {
        this.rootView = linearLayout;
        this.finderDetailNextFacet = linearLayout2;
        this.finderDetailNextFacetHeading = materialTextView;
        this.finderDetailNextFacetText = materialTextView2;
        this.finderitemRowDisneyFastpass = materialTextView3;
        this.finderitemRowFacetHeader = materialTextView4;
        this.finderitemRowFacetValue = materialTextView5;
    }

    public static FinderitemRowFacetShowtimesBinding bind(View view) {
        int i = R.id.finder_detail_next_facet;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.finder_detail_next_facet_heading;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.finder_detail_next_facet_text;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R.id.finderitem_row_disney_fastpass;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.finderitem_row_facet_header;
                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView4 != null) {
                            i = R.id.finderitem_row_facet_value;
                            MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView5 != null) {
                                return new FinderitemRowFacetShowtimesBinding((LinearLayout) view, linearLayout, materialTextView, materialTextView2, materialTextView3, materialTextView4, materialTextView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderitemRowFacetShowtimesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderitemRowFacetShowtimesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finderitem_row_facet_showtimes, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class NearbyItemLayoutBinding implements ViewBinding {
    public final LinearLayout cardView;
    public final LinearLayout couponLayout;
    public final MaterialTextView distanceTextView;
    public final View dividerView;
    public final LinearLayout dpaLayout;
    public final MaterialTextView locationTextView;
    public final TextView locationsTextView;
    public final LinearLayout normalFacetLayout;
    private final LinearLayout rootView;
    public final LinearLayout showTimeLayout;
    public final TextView showTimeTextView;
    public final View spacingView;
    public final TextView titleTextView;

    private NearbyItemLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, MaterialTextView materialTextView, View view, LinearLayout linearLayout4, MaterialTextView materialTextView2, TextView textView, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView2, View view2, TextView textView3) {
        this.rootView = linearLayout;
        this.cardView = linearLayout2;
        this.couponLayout = linearLayout3;
        this.distanceTextView = materialTextView;
        this.dividerView = view;
        this.dpaLayout = linearLayout4;
        this.locationTextView = materialTextView2;
        this.locationsTextView = textView;
        this.normalFacetLayout = linearLayout5;
        this.showTimeLayout = linearLayout6;
        this.showTimeTextView = textView2;
        this.spacingView = view2;
        this.titleTextView = textView3;
    }

    public static NearbyItemLayoutBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.couponLayout;
        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout2 != null) {
            i = R.id.distanceTextView;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.dividerView))) != null) {
                i = R.id.dpaLayout;
                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout3 != null) {
                    i = R.id.locationTextView;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.locationsTextView;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.normal_facet_layout;
                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout4 != null) {
                                i = R.id.showTimeLayout;
                                LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout5 != null) {
                                    i = R.id.showTimeTextView;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.spacingView))) != null) {
                                        i = R.id.titleTextView;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView3 != null) {
                                            return new NearbyItemLayoutBinding(linearLayout, linearLayout, linearLayout2, materialTextView, viewFindChildViewById, linearLayout3, materialTextView2, textView, linearLayout4, linearLayout5, textView2, viewFindChildViewById2, textView3);
                                        }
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

    public static NearbyItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NearbyItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.nearby_item_layout, viewGroup, false);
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

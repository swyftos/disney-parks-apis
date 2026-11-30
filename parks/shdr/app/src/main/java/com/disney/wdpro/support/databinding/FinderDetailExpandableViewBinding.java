package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FinderDetailExpandableViewBinding implements ViewBinding {
    public final View expandableDividerView;
    public final LinearLayout expandableView;
    public final ImageView expandableViewArrow;
    public final LinearLayout expandableViewExpandedView;
    public final ImageView expandableViewIcon;
    public final MaterialTextView expandableViewTitle;
    private final LinearLayout rootView;

    private FinderDetailExpandableViewBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, ImageView imageView, LinearLayout linearLayout3, ImageView imageView2, MaterialTextView materialTextView) {
        this.rootView = linearLayout;
        this.expandableDividerView = view;
        this.expandableView = linearLayout2;
        this.expandableViewArrow = imageView;
        this.expandableViewExpandedView = linearLayout3;
        this.expandableViewIcon = imageView2;
        this.expandableViewTitle = materialTextView;
    }

    public static FinderDetailExpandableViewBinding bind(View view) {
        int i = R.id.expandableDividerView;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.expandable_view_arrow;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.expandable_view_expanded_view;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.expandable_view_icon;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.expandable_view_title;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            return new FinderDetailExpandableViewBinding(linearLayout, viewFindChildViewById, linearLayout, imageView, linearLayout2, imageView2, materialTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailExpandableViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailExpandableViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_expandable_view, viewGroup, false);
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

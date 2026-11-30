package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.views.FacilityListRecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentFinderListBinding implements ViewBinding {
    public final LinearLayout filterEmptyLayout;
    public final FacilityListRecyclerView finderList;
    public final FrameLayout finderListFL;
    public final ImageView noResultImage;
    public final TextView noResultTip;
    private final FrameLayout rootView;
    public final View viewBottomGradient;
    public final LinearLayout viewNoResults;

    private FragmentFinderListBinding(FrameLayout frameLayout, LinearLayout linearLayout, FacilityListRecyclerView facilityListRecyclerView, FrameLayout frameLayout2, ImageView imageView, TextView textView, View view, LinearLayout linearLayout2) {
        this.rootView = frameLayout;
        this.filterEmptyLayout = linearLayout;
        this.finderList = facilityListRecyclerView;
        this.finderListFL = frameLayout2;
        this.noResultImage = imageView;
        this.noResultTip = textView;
        this.viewBottomGradient = view;
        this.viewNoResults = linearLayout2;
    }

    public static FragmentFinderListBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.filter_empty_layout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.finder_list;
            FacilityListRecyclerView facilityListRecyclerView = (FacilityListRecyclerView) ViewBindings.findChildViewById(view, i);
            if (facilityListRecyclerView != null) {
                FrameLayout frameLayout = (FrameLayout) view;
                i = R.id.no_result_image;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.no_result_tip;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_bottom_gradient))) != null) {
                        i = R.id.view_no_results;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            return new FragmentFinderListBinding(frameLayout, linearLayout, facilityListRecyclerView, frameLayout, imageView, textView, viewFindChildViewById, linearLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentFinderListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFinderListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_finder_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}

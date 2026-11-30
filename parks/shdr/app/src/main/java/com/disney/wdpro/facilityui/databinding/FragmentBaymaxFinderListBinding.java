package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentBaymaxFinderListBinding implements ViewBinding {
    public final FrameLayout baymaxListFragmentContainer;
    public final RelativeLayout categoryAndSortView;
    public final TextView defaultSortText;
    public final TextView distanceSortText;
    public final ImageView filterIcon;
    public final LinearLayout filterLayout;
    public final RelativeLayout filterOptionsContainer;
    public final TextView filterText;
    public final LinearLayout finderListDragLayout;
    public final FrameLayout listContainer;
    public final RecyclerView recyclerViewTypeSelect;
    private final FrameLayout rootView;
    public final View scrollBoxView;
    public final TextView titleTips;
    public final View verticalDivider;
    public final View viewPlaceHolder;
    public final LinearLayout waitTimeLayout;
    public final ImageView waitTimeNormalSort;
    public final ImageView waitTimeReversalSort;
    public final TextView waitTimeSortText;

    private FragmentBaymaxFinderListBinding(FrameLayout frameLayout, FrameLayout frameLayout2, RelativeLayout relativeLayout, TextView textView, TextView textView2, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView3, LinearLayout linearLayout2, FrameLayout frameLayout3, RecyclerView recyclerView, View view, TextView textView4, View view2, View view3, LinearLayout linearLayout3, ImageView imageView2, ImageView imageView3, TextView textView5) {
        this.rootView = frameLayout;
        this.baymaxListFragmentContainer = frameLayout2;
        this.categoryAndSortView = relativeLayout;
        this.defaultSortText = textView;
        this.distanceSortText = textView2;
        this.filterIcon = imageView;
        this.filterLayout = linearLayout;
        this.filterOptionsContainer = relativeLayout2;
        this.filterText = textView3;
        this.finderListDragLayout = linearLayout2;
        this.listContainer = frameLayout3;
        this.recyclerViewTypeSelect = recyclerView;
        this.scrollBoxView = view;
        this.titleTips = textView4;
        this.verticalDivider = view2;
        this.viewPlaceHolder = view3;
        this.waitTimeLayout = linearLayout3;
        this.waitTimeNormalSort = imageView2;
        this.waitTimeReversalSort = imageView3;
        this.waitTimeSortText = textView5;
    }

    public static FragmentBaymaxFinderListBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.categoryAndSortView;
        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
        if (relativeLayout != null) {
            i = R.id.defaultSortText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.distanceSortText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.filter_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.filterLayout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.filterOptionsContainer;
                            RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout2 != null) {
                                i = R.id.filterText;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.finderListDragLayout;
                                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.listContainer;
                                        FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                        if (frameLayout2 != null) {
                                            i = R.id.recyclerViewTypeSelect;
                                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                            if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.scrollBoxView))) != null) {
                                                i = R.id.titleTips;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.verticalDivider))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.viewPlaceHolder))) != null) {
                                                    i = R.id.waitTimeLayout;
                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout3 != null) {
                                                        i = R.id.waitTimeNormalSort;
                                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                        if (imageView2 != null) {
                                                            i = R.id.waitTimeReversalSort;
                                                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                            if (imageView3 != null) {
                                                                i = R.id.waitTimeSortText;
                                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView5 != null) {
                                                                    return new FragmentBaymaxFinderListBinding(frameLayout, frameLayout, relativeLayout, textView, textView2, imageView, linearLayout, relativeLayout2, textView3, linearLayout2, frameLayout2, recyclerView, viewFindChildViewById, textView4, viewFindChildViewById2, viewFindChildViewById3, linearLayout3, imageView2, imageView3, textView5);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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

    public static FragmentBaymaxFinderListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentBaymaxFinderListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_baymax_finder_list, viewGroup, false);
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

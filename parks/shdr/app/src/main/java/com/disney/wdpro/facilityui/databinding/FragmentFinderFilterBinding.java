package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentFinderFilterBinding implements ViewBinding {
    public final TextView filterApply;
    public final TextView filterClear;
    public final ImageView filterClose;
    public final Button filterComplete;
    public final LinearLayout filterGroupContainer;
    public final RelativeLayout filterHeader;
    public final Button filterReset;
    public final TextView filterTitle;
    public final RelativeLayout finderFilterLayout;
    public final LinearLayout llFilterContent;
    private final LinearLayout rootView;
    public final ScrollView scrollFinderFilter;
    public final View separator;

    private FragmentFinderFilterBinding(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, Button button, LinearLayout linearLayout2, RelativeLayout relativeLayout, Button button2, TextView textView3, RelativeLayout relativeLayout2, LinearLayout linearLayout3, ScrollView scrollView, View view) {
        this.rootView = linearLayout;
        this.filterApply = textView;
        this.filterClear = textView2;
        this.filterClose = imageView;
        this.filterComplete = button;
        this.filterGroupContainer = linearLayout2;
        this.filterHeader = relativeLayout;
        this.filterReset = button2;
        this.filterTitle = textView3;
        this.finderFilterLayout = relativeLayout2;
        this.llFilterContent = linearLayout3;
        this.scrollFinderFilter = scrollView;
        this.separator = view;
    }

    public static FragmentFinderFilterBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.filter_apply;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.filter_clear;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.filter_close;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.filter_complete;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.filter_group_container;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.filter_header;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                i = R.id.filter_reset;
                                Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                if (button2 != null) {
                                    i = R.id.filter_title;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.finder_filter_layout;
                                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                        if (relativeLayout2 != null) {
                                            i = R.id.ll_filter_content;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.scroll_finder_filter;
                                                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                                if (scrollView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.separator))) != null) {
                                                    return new FragmentFinderFilterBinding((LinearLayout) view, textView, textView2, imageView, button, linearLayout, relativeLayout, button2, textView3, relativeLayout2, linearLayout2, scrollView, viewFindChildViewById);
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

    public static FragmentFinderFilterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentFinderFilterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_finder_filter, viewGroup, false);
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

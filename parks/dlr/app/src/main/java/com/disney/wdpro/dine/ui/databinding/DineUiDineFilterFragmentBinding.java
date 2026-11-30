package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiDineFilterFragmentBinding implements a {
    public final TextView filterApply;
    public final TextView filterClear;
    public final TextView filterClose;
    public final FrameLayout filterFooter;
    public final LinearLayout filterGroupContainer;
    public final RelativeLayout filterHeader;
    public final TextView filterTitle;
    public final LinearLayout llFilterContent;
    private final LinearLayout rootView;
    public final ScrollView scrollFinderFilter;
    public final View separator;
    public final TextView tvNoFilters;

    private DineUiDineFilterFragmentBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, FrameLayout frameLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, TextView textView4, LinearLayout linearLayout3, ScrollView scrollView, View view, TextView textView5) {
        this.rootView = linearLayout;
        this.filterApply = textView;
        this.filterClear = textView2;
        this.filterClose = textView3;
        this.filterFooter = frameLayout;
        this.filterGroupContainer = linearLayout2;
        this.filterHeader = relativeLayout;
        this.filterTitle = textView4;
        this.llFilterContent = linearLayout3;
        this.scrollFinderFilter = scrollView;
        this.separator = view;
        this.tvNoFilters = textView5;
    }

    public static DineUiDineFilterFragmentBinding bind(View view) {
        View viewA;
        int i = R.id.filter_apply;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.filter_clear;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.filter_close;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.filter_footer;
                    FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                    if (frameLayout != null) {
                        i = R.id.filter_group_container;
                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                        if (linearLayout != null) {
                            i = R.id.filter_header;
                            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                            if (relativeLayout != null) {
                                i = R.id.filter_title;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null) {
                                    i = R.id.ll_filter_content;
                                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.scroll_finder_filter;
                                        ScrollView scrollView = (ScrollView) b.a(view, i);
                                        if (scrollView != null && (viewA = b.a(view, (i = R.id.separator))) != null) {
                                            i = R.id.tv_no_filters;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                return new DineUiDineFilterFragmentBinding((LinearLayout) view, textView, textView2, textView3, frameLayout, linearLayout, relativeLayout, textView4, linearLayout2, scrollView, viewA, textView5);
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

    public static DineUiDineFilterFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiDineFilterFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_dine_filter_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class MyPlansFilterFragmentBinding implements a {
    public final GlueTextView filterApply;
    public final GlueTextView filterClear;
    public final TextView filterClose;
    public final FrameLayout filterFooter;
    public final LinearLayout filterGroupContainer;
    public final RelativeLayout filterHeader;
    public final TextView filterTitle;
    public final LinearLayout llFilterContent;
    private final RelativeLayout rootView;
    public final ScrollView scrollFinderFilter;
    public final View separator;

    private MyPlansFilterFragmentBinding(RelativeLayout relativeLayout, GlueTextView glueTextView, GlueTextView glueTextView2, TextView textView, FrameLayout frameLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView2, LinearLayout linearLayout2, ScrollView scrollView, View view) {
        this.rootView = relativeLayout;
        this.filterApply = glueTextView;
        this.filterClear = glueTextView2;
        this.filterClose = textView;
        this.filterFooter = frameLayout;
        this.filterGroupContainer = linearLayout;
        this.filterHeader = relativeLayout2;
        this.filterTitle = textView2;
        this.llFilterContent = linearLayout2;
        this.scrollFinderFilter = scrollView;
        this.separator = view;
    }

    public static MyPlansFilterFragmentBinding bind(View view) {
        GlueTextView glueTextViewA;
        View viewA;
        int i = R.id.filter_apply;
        GlueTextView glueTextViewA2 = b.a(view, i);
        if (glueTextViewA2 != null && (glueTextViewA = b.a(view, (i = R.id.filter_clear))) != null) {
            i = R.id.filter_close;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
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
                            TextView textView2 = (TextView) b.a(view, i);
                            if (textView2 != null) {
                                i = R.id.ll_filter_content;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                if (linearLayout2 != null) {
                                    i = R.id.scroll_finder_filter;
                                    ScrollView scrollView = (ScrollView) b.a(view, i);
                                    if (scrollView != null && (viewA = b.a(view, (i = R.id.separator))) != null) {
                                        return new MyPlansFilterFragmentBinding((RelativeLayout) view, glueTextViewA2, glueTextViewA, textView, frameLayout, linearLayout, relativeLayout, textView2, linearLayout2, scrollView, viewA);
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

    public static MyPlansFilterFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyPlansFilterFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.my_plans_filter_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ViewDineExpandableDefaultBinding implements a {
    public final ImageView ivDineExpandableViewArrow;
    public final ImageView ivDineExpandableViewIcon;
    public final RelativeLayout llDineExpandableTitleContainerView;
    public final LinearLayout llDineExpandableView;
    public final LinearLayout llDineExpandableViewExpandedView;
    private final LinearLayout rootView;
    public final TextView tvDineExpandableViewTitle;

    private ViewDineExpandableDefaultBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView) {
        this.rootView = linearLayout;
        this.ivDineExpandableViewArrow = imageView;
        this.ivDineExpandableViewIcon = imageView2;
        this.llDineExpandableTitleContainerView = relativeLayout;
        this.llDineExpandableView = linearLayout2;
        this.llDineExpandableViewExpandedView = linearLayout3;
        this.tvDineExpandableViewTitle = textView;
    }

    public static ViewDineExpandableDefaultBinding bind(View view) {
        int i = R.id.iv_dine_expandable_view_arrow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.iv_dine_expandable_view_icon;
            ImageView imageView2 = (ImageView) b.a(view, i);
            if (imageView2 != null) {
                i = R.id.ll_dine_expandable_title_container_view;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = R.id.ll_dine_expandable_view_expanded_view;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.tv_dine_expandable_view_title;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            return new ViewDineExpandableDefaultBinding(linearLayout, imageView, imageView2, relativeLayout, linearLayout, linearLayout2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewDineExpandableDefaultBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewDineExpandableDefaultBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_dine_expandable_default, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.list_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaStickySectionTitleBinding implements a {
    public final FrameLayout ctaContainer;
    public final TextView maCtaText;
    public final ConstraintLayout maSectionTitleContainer;
    public final View maStickySectionTitleSeparatorBottom;
    public final TextView maStickySectionTitleText;
    private final ConstraintLayout rootView;
    public final View stickyTitleTextAccessibilityView;

    private MaStickySectionTitleBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, TextView textView, ConstraintLayout constraintLayout2, View view, TextView textView2, View view2) {
        this.rootView = constraintLayout;
        this.ctaContainer = frameLayout;
        this.maCtaText = textView;
        this.maSectionTitleContainer = constraintLayout2;
        this.maStickySectionTitleSeparatorBottom = view;
        this.maStickySectionTitleText = textView2;
        this.stickyTitleTextAccessibilityView = view2;
    }

    public static MaStickySectionTitleBinding bind(View view) {
        View viewA;
        int i = R.id.ctaContainer;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.ma_cta_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.ma_sticky_section_title_separator_bottom;
                View viewA2 = b.a(view, i);
                if (viewA2 != null) {
                    i = R.id.ma_sticky_section_title_text;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null && (viewA = b.a(view, (i = R.id.stickyTitleTextAccessibilityView))) != null) {
                        return new MaStickySectionTitleBinding(constraintLayout, frameLayout, textView, constraintLayout, viewA2, textView2, viewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaStickySectionTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaStickySectionTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_sticky_section_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipboardStickyHeaderBinding implements a {
    public final TextView orionCtaText;
    public final ConstraintLayout orionStickyHeaderContainer;
    public final FrameLayout orionStickyHeaderCtaContainer;
    public final TextView orionStickyHeaderTitleText;
    private final ConstraintLayout rootView;

    private OrionTipboardStickyHeaderBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, FrameLayout frameLayout, TextView textView2) {
        this.rootView = constraintLayout;
        this.orionCtaText = textView;
        this.orionStickyHeaderContainer = constraintLayout2;
        this.orionStickyHeaderCtaContainer = frameLayout;
        this.orionStickyHeaderTitleText = textView2;
    }

    public static OrionTipboardStickyHeaderBinding bind(View view) {
        int i = R.id.orion_cta_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.orion_sticky_header_cta_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.orion_sticky_header_title_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new OrionTipboardStickyHeaderBinding(constraintLayout, textView, constraintLayout, frameLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionTipboardStickyHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardStickyHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_sticky_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

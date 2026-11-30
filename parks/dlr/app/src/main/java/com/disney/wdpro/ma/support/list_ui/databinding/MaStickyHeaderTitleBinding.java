package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.list_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaStickyHeaderTitleBinding implements a {
    public final TextView maCtaText;
    public final ConstraintLayout maStickyHeaderContainer;
    public final TextView maStickyHeaderTitleText;
    private final ConstraintLayout rootView;

    private MaStickyHeaderTitleBinding(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, TextView textView2) {
        this.rootView = constraintLayout;
        this.maCtaText = textView;
        this.maStickyHeaderContainer = constraintLayout2;
        this.maStickyHeaderTitleText = textView2;
    }

    public static MaStickyHeaderTitleBinding bind(View view) {
        int i = R.id.ma_cta_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i2 = R.id.ma_sticky_header_title_text;
            TextView textView2 = (TextView) b.a(view, i2);
            if (textView2 != null) {
                return new MaStickyHeaderTitleBinding(constraintLayout, textView, constraintLayout, textView2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaStickyHeaderTitleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaStickyHeaderTitleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_sticky_header_title, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

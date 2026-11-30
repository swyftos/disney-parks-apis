package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.TextViewWithClickableSpans;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiClickableSpansViewBinderItemBinding implements a {
    public final TextViewWithClickableSpans clickableSpansDaTextView;
    public final LinearLayout clickableSpansDaTextViewLayout;
    private final LinearLayout rootView;

    private DineUiClickableSpansViewBinderItemBinding(LinearLayout linearLayout, TextViewWithClickableSpans textViewWithClickableSpans, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.clickableSpansDaTextView = textViewWithClickableSpans;
        this.clickableSpansDaTextViewLayout = linearLayout2;
    }

    public static DineUiClickableSpansViewBinderItemBinding bind(View view) {
        int i = R.id.clickableSpansDaTextView;
        TextViewWithClickableSpans textViewWithClickableSpans = (TextViewWithClickableSpans) b.a(view, i);
        if (textViewWithClickableSpans == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new DineUiClickableSpansViewBinderItemBinding(linearLayout, textViewWithClickableSpans, linearLayout);
    }

    public static DineUiClickableSpansViewBinderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiClickableSpansViewBinderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_clickable_spans_view_binder_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

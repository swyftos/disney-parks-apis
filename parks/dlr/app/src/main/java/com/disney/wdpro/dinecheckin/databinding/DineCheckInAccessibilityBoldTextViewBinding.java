package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInAccessibilityBoldTextViewBinding implements a {
    public final TextView checkInAccessibilityPrompt;
    private final TextView rootView;

    private DineCheckInAccessibilityBoldTextViewBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.checkInAccessibilityPrompt = textView2;
    }

    public static DineCheckInAccessibilityBoldTextViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new DineCheckInAccessibilityBoldTextViewBinding(textView, textView);
    }

    public static DineCheckInAccessibilityBoldTextViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInAccessibilityBoldTextViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_accessibility_bold_text_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}

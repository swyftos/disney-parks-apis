package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInAccessibilityOptionsPromptViewBinding implements a {
    public final TextView checkInAccessibilityPrompt;
    private final TextView rootView;

    private DineCheckInAccessibilityOptionsPromptViewBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.checkInAccessibilityPrompt = textView2;
    }

    public static DineCheckInAccessibilityOptionsPromptViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new DineCheckInAccessibilityOptionsPromptViewBinding(textView, textView);
    }

    public static DineCheckInAccessibilityOptionsPromptViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInAccessibilityOptionsPromptViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_accessibility_options_prompt_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public TextView getRoot() {
        return this.rootView;
    }
}

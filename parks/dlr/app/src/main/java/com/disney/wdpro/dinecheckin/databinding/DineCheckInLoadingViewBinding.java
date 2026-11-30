package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.support.widget.ProgressWheel;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInLoadingViewBinding implements a {
    public final TextView loadingDescriptionTextView;
    public final LinearLayout loadingLinearLayout;
    public final ProgressWheel loadingProgressWheel;
    private final LinearLayout rootView;

    private DineCheckInLoadingViewBinding(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, ProgressWheel progressWheel) {
        this.rootView = linearLayout;
        this.loadingDescriptionTextView = textView;
        this.loadingLinearLayout = linearLayout2;
        this.loadingProgressWheel = progressWheel;
    }

    public static DineCheckInLoadingViewBinding bind(View view) {
        int i = R.id.loadingDescriptionTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = R.id.loadingProgressWheel;
            ProgressWheel progressWheelA = b.a(view, i2);
            if (progressWheelA != null) {
                return new DineCheckInLoadingViewBinding(linearLayout, textView, linearLayout, progressWheelA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInLoadingViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInLoadingViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_loading_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

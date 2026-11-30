package com.disney.wdpro.dinecheckin.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dinecheckin.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DineCheckInSummaryRecyclerItemBinding implements a {
    public final ConstraintLayout constraintLayout;
    public final TextView gratuityWarningTextView;
    private final ConstraintLayout rootView;
    public final ImageView summaryIconImageView;
    public final TextView summarySubTitleTextView;
    public final TextView summaryTitleTextView;

    private DineCheckInSummaryRecyclerItemBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.constraintLayout = constraintLayout2;
        this.gratuityWarningTextView = textView;
        this.summaryIconImageView = imageView;
        this.summarySubTitleTextView = textView2;
        this.summaryTitleTextView = textView3;
    }

    public static DineCheckInSummaryRecyclerItemBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.gratuityWarningTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.summaryIconImageView;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.summarySubTitleTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.summaryTitleTextView;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new DineCheckInSummaryRecyclerItemBinding(constraintLayout, constraintLayout, textView, imageView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineCheckInSummaryRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineCheckInSummaryRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_check_in_summary_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

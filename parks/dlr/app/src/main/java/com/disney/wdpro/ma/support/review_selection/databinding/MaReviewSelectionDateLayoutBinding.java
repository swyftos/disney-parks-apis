package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.review_selection.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaReviewSelectionDateLayoutBinding implements a {
    public final TextView dateTextView;
    private final ConstraintLayout rootView;

    private MaReviewSelectionDateLayoutBinding(ConstraintLayout constraintLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.dateTextView = textView;
    }

    public static MaReviewSelectionDateLayoutBinding bind(View view) {
        int i = R.id.dateTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new MaReviewSelectionDateLayoutBinding((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReviewSelectionDateLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionDateLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_date_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

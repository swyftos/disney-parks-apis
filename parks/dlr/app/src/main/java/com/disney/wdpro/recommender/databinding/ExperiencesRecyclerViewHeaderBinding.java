package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ExperiencesRecyclerViewHeaderBinding implements a {
    public final TextView recyclerViewDescription;
    public final View recyclerViewDivider;
    public final TextView recyclerViewTitle;
    private final ConstraintLayout rootView;

    private ExperiencesRecyclerViewHeaderBinding(ConstraintLayout constraintLayout, TextView textView, View view, TextView textView2) {
        this.rootView = constraintLayout;
        this.recyclerViewDescription = textView;
        this.recyclerViewDivider = view;
        this.recyclerViewTitle = textView2;
    }

    public static ExperiencesRecyclerViewHeaderBinding bind(View view) {
        View viewA;
        int i = R.id.recyclerViewDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (viewA = b.a(view, (i = R.id.recyclerViewDivider))) != null) {
            i = R.id.recyclerViewTitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ExperiencesRecyclerViewHeaderBinding((ConstraintLayout) view, textView, viewA, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ExperiencesRecyclerViewHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ExperiencesRecyclerViewHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.experiences_recycler_view_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

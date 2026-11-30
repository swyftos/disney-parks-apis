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
public final class RecyclerViewHeaderBinding implements a {
    public final TextView recyclerViewDescription;
    public final TextView recyclerViewTitle;
    private final ConstraintLayout rootView;

    private RecyclerViewHeaderBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.recyclerViewDescription = textView;
        this.recyclerViewTitle = textView2;
    }

    public static RecyclerViewHeaderBinding bind(View view) {
        int i = R.id.recyclerViewDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.recyclerViewTitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new RecyclerViewHeaderBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RecyclerViewHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RecyclerViewHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.recycler_view_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

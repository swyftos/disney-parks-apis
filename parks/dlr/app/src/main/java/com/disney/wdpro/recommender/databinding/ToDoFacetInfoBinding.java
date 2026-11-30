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
public final class ToDoFacetInfoBinding implements a {
    public final TextView facetIcon;
    public final TextView facetTitle;
    private final ConstraintLayout rootView;

    private ToDoFacetInfoBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.facetIcon = textView;
        this.facetTitle = textView2;
    }

    public static ToDoFacetInfoBinding bind(View view) {
        int i = R.id.facetIcon;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.facetTitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ToDoFacetInfoBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ToDoFacetInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ToDoFacetInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.to_do_facet_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

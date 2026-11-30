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
public final class CategoryHeaderItemBinding implements a {
    public final TextView categoryHeaderMessage;
    public final TextView categoryHeaderTitle;
    private final ConstraintLayout rootView;

    private CategoryHeaderItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.categoryHeaderMessage = textView;
        this.categoryHeaderTitle = textView2;
    }

    public static CategoryHeaderItemBinding bind(View view) {
        int i = R.id.categoryHeaderMessage;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.categoryHeaderTitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new CategoryHeaderItemBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CategoryHeaderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CategoryHeaderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.category_header_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

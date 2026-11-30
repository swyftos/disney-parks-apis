package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemReviewImportantDetailsPolicyBinding implements a {
    private final LinearLayout rootView;
    public final TextView textviewDescription;

    private ItemReviewImportantDetailsPolicyBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.textviewDescription = textView;
    }

    public static ItemReviewImportantDetailsPolicyBinding bind(View view) {
        int i = R.id.textview_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ItemReviewImportantDetailsPolicyBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemReviewImportantDetailsPolicyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemReviewImportantDetailsPolicyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_review_important_details_policy, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiFacetDescriptionItemBinding implements a {
    public final TextView descriptionText;
    private final LinearLayout rootView;
    public final TextView secondaryDescriptionText;
    public final TextView titleText;

    private DineUiFacetDescriptionItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.descriptionText = textView;
        this.secondaryDescriptionText = textView2;
        this.titleText = textView3;
    }

    public static DineUiFacetDescriptionItemBinding bind(View view) {
        int i = R.id.descriptionText;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.secondaryDescriptionText;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.titleText;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new DineUiFacetDescriptionItemBinding((LinearLayout) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiFacetDescriptionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiFacetDescriptionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_facet_description_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

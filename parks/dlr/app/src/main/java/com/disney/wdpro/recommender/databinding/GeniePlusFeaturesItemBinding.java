package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class GeniePlusFeaturesItemBinding implements a {
    public final View experienceDivider;
    public final TextView icon;
    private final LinearLayout rootView;
    public final TextView title;

    private GeniePlusFeaturesItemBinding(LinearLayout linearLayout, View view, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.experienceDivider = view;
        this.icon = textView;
        this.title = textView2;
    }

    public static GeniePlusFeaturesItemBinding bind(View view) {
        int i = R.id.experienceDivider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new GeniePlusFeaturesItemBinding((LinearLayout) view, viewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GeniePlusFeaturesItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GeniePlusFeaturesItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.genie_plus_features_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

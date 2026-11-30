package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeFeatureStickyDescriptionItemBinding implements a {
    private final LinearLayout rootView;
    public final TextView txtFeatureStickyDescriptionContent;
    public final TextView txtFeatureStickyDescriptionTitle;

    private IncludeFeatureStickyDescriptionItemBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.txtFeatureStickyDescriptionContent = textView;
        this.txtFeatureStickyDescriptionTitle = textView2;
    }

    public static IncludeFeatureStickyDescriptionItemBinding bind(View view) {
        int i = R.id.txt_feature_sticky_description_content;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.txt_feature_sticky_description_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new IncludeFeatureStickyDescriptionItemBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeFeatureStickyDescriptionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeFeatureStickyDescriptionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_feature_sticky_description_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

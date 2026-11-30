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
public final class ItemTextAndDescriptionBinding implements a {
    private final LinearLayout rootView;
    public final TextView textviewDescription;
    public final TextView textviewTitle;

    private ItemTextAndDescriptionBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.textviewDescription = textView;
        this.textviewTitle = textView2;
    }

    public static ItemTextAndDescriptionBinding bind(View view) {
        int i = R.id.textview_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.textview_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ItemTextAndDescriptionBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemTextAndDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemTextAndDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_text_and_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

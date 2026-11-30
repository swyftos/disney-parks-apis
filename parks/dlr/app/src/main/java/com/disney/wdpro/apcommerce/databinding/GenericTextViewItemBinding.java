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
public final class GenericTextViewItemBinding implements a {
    public final TextView genericTextview;
    private final LinearLayout rootView;

    private GenericTextViewItemBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.genericTextview = textView;
    }

    public static GenericTextViewItemBinding bind(View view) {
        int i = R.id.generic_textview;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new GenericTextViewItemBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static GenericTextViewItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static GenericTextViewItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.generic_text_view_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

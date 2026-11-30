package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiSpecialRequestsDietaryHeaderDescriptionItemBinding implements a {
    public final TextView dietaryRequestDescriptionTextView;
    public final TextView dietaryRequestHeaderTextView;
    private final RelativeLayout rootView;

    private DineUiSpecialRequestsDietaryHeaderDescriptionItemBinding(RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.dietaryRequestDescriptionTextView = textView;
        this.dietaryRequestHeaderTextView = textView2;
    }

    public static DineUiSpecialRequestsDietaryHeaderDescriptionItemBinding bind(View view) {
        int i = R.id.dietaryRequestDescriptionTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.dietaryRequestHeaderTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new DineUiSpecialRequestsDietaryHeaderDescriptionItemBinding((RelativeLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiSpecialRequestsDietaryHeaderDescriptionItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiSpecialRequestsDietaryHeaderDescriptionItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_special_requests_dietary_header_description_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ItemHeaderDescriptionBinding implements a {
    public final TextView descriptionText;
    public final RelativeLayout headerDescriptionContainer;
    public final TextView headerText;
    private final RelativeLayout rootView;

    private ItemHeaderDescriptionBinding(RelativeLayout relativeLayout, TextView textView, RelativeLayout relativeLayout2, TextView textView2) {
        this.rootView = relativeLayout;
        this.descriptionText = textView;
        this.headerDescriptionContainer = relativeLayout2;
        this.headerText = textView2;
    }

    public static ItemHeaderDescriptionBinding bind(View view) {
        int i = R.id.description_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            int i2 = R.id.header_text;
            TextView textView2 = (TextView) b.a(view, i2);
            if (textView2 != null) {
                return new ItemHeaderDescriptionBinding(relativeLayout, textView, relativeLayout, textView2);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemHeaderDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemHeaderDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_header_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

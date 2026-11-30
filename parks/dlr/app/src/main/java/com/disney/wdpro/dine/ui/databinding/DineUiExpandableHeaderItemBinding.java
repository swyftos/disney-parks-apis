package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiExpandableHeaderItemBinding implements a {
    public final TextView headerText;
    public final ImageView norgy;
    private final RelativeLayout rootView;

    private DineUiExpandableHeaderItemBinding(RelativeLayout relativeLayout, TextView textView, ImageView imageView) {
        this.rootView = relativeLayout;
        this.headerText = textView;
        this.norgy = imageView;
    }

    public static DineUiExpandableHeaderItemBinding bind(View view) {
        int i = R.id.headerText;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.norgy;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                return new DineUiExpandableHeaderItemBinding((RelativeLayout) view, textView, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiExpandableHeaderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiExpandableHeaderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_expandable_header_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class CommonCustomExpandableHeaderBinding implements a {
    public final ImageView expandableCopyArrow;
    public final TextView expandableCopyTitle;
    public final RelativeLayout expandableVisibleHeader;
    private final RelativeLayout rootView;

    private CommonCustomExpandableHeaderBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.expandableCopyArrow = imageView;
        this.expandableCopyTitle = textView;
        this.expandableVisibleHeader = relativeLayout2;
    }

    public static CommonCustomExpandableHeaderBinding bind(View view) {
        int i = R.id.expandable_copy_arrow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.expandable_copy_title;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                return new CommonCustomExpandableHeaderBinding(relativeLayout, imageView, textView, relativeLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommonCustomExpandableHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommonCustomExpandableHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.common_custom_expandable_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

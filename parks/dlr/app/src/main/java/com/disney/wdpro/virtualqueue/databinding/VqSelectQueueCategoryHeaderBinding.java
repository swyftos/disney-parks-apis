package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class VqSelectQueueCategoryHeaderBinding implements a {
    public final View bottomLine;
    public final LinearLayout categoryHeader;
    private final LinearLayout rootView;
    public final TextView titleText;

    private VqSelectQueueCategoryHeaderBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.bottomLine = view;
        this.categoryHeader = linearLayout2;
        this.titleText = textView;
    }

    public static VqSelectQueueCategoryHeaderBinding bind(View view) {
        int i = R.id.bottomLine;
        View viewA = b.a(view, i);
        if (viewA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = R.id.titleText;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                return new VqSelectQueueCategoryHeaderBinding(linearLayout, viewA, linearLayout, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqSelectQueueCategoryHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqSelectQueueCategoryHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_select_queue_category_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

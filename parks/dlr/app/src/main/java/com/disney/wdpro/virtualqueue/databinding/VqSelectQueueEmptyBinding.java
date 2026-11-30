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
public final class VqSelectQueueEmptyBinding implements a {
    private final LinearLayout rootView;
    public final TextView selectQueueEmptyDetail;

    private VqSelectQueueEmptyBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.selectQueueEmptyDetail = textView;
    }

    public static VqSelectQueueEmptyBinding bind(View view) {
        int i = R.id.selectQueueEmptyDetail;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new VqSelectQueueEmptyBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqSelectQueueEmptyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqSelectQueueEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_select_queue_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqSelectQueueDisclaimerBinding implements a {
    public final TextView disclaimerText;
    private final FrameLayout rootView;

    private VqSelectQueueDisclaimerBinding(FrameLayout frameLayout, TextView textView) {
        this.rootView = frameLayout;
        this.disclaimerText = textView;
    }

    public static VqSelectQueueDisclaimerBinding bind(View view) {
        int i = R.id.disclaimerText;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new VqSelectQueueDisclaimerBinding((FrameLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqSelectQueueDisclaimerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqSelectQueueDisclaimerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_select_queue_disclaimer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}

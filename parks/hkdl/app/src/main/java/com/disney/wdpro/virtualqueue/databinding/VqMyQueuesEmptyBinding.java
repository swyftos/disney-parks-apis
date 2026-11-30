package com.disney.wdpro.virtualqueue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.virtualqueue.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class VqMyQueuesEmptyBinding implements a {
    public final ImageView bottomShadow;
    public final TextView emptyDetail;
    public final Button joinButton;
    private final LinearLayout rootView;

    private VqMyQueuesEmptyBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, Button button) {
        this.rootView = linearLayout;
        this.bottomShadow = imageView;
        this.emptyDetail = textView;
        this.joinButton = button;
    }

    public static VqMyQueuesEmptyBinding bind(View view) {
        int i = R.id.bottomShadow;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.emptyDetail;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.joinButton;
                Button button = (Button) b.a(view, i);
                if (button != null) {
                    return new VqMyQueuesEmptyBinding((LinearLayout) view, imageView, textView, button);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static VqMyQueuesEmptyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VqMyQueuesEmptyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vq_my_queues_empty, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

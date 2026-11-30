package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.hkdlcore.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class EmptyViewBinding implements a {
    public final HyperionButton btn2Action;
    public final HyperionButton btnAction;
    public final ImageView imgEmpty;
    private final LinearLayout rootView;
    public final TextView tvEmptyContent;
    public final TextView tvEmptyTitle;
    public final LinearLayout viewContainer;

    private EmptyViewBinding(LinearLayout linearLayout, HyperionButton hyperionButton, HyperionButton hyperionButton2, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.btn2Action = hyperionButton;
        this.btnAction = hyperionButton2;
        this.imgEmpty = imageView;
        this.tvEmptyContent = textView;
        this.tvEmptyTitle = textView2;
        this.viewContainer = linearLayout2;
    }

    public static EmptyViewBinding bind(View view) {
        HyperionButton hyperionButtonA;
        int i = R.id.btn2Action;
        HyperionButton hyperionButtonA2 = b.a(view, i);
        if (hyperionButtonA2 != null && (hyperionButtonA = b.a(view, (i = R.id.btnAction))) != null) {
            i = R.id.imgEmpty;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.tvEmptyContent;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tvEmptyTitle;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new EmptyViewBinding(linearLayout, hyperionButtonA2, hyperionButtonA, imageView, textView, textView2, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static EmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.empty_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

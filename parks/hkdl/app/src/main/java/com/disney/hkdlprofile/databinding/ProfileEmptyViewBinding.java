package com.disney.hkdlprofile.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.hkdlprofile.R;
import com.disney.wdpro.support.views.HyperionButton;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class ProfileEmptyViewBinding implements a {
    public final HyperionButton btnAction;
    public final ImageView imgEmpty;
    private final LinearLayout rootView;
    public final TextView tvEmptyContent;
    public final TextView tvEmptyTitle;
    public final LinearLayout viewContainer;

    private ProfileEmptyViewBinding(LinearLayout linearLayout, HyperionButton hyperionButton, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.btnAction = hyperionButton;
        this.imgEmpty = imageView;
        this.tvEmptyContent = textView;
        this.tvEmptyTitle = textView2;
        this.viewContainer = linearLayout2;
    }

    public static ProfileEmptyViewBinding bind(View view) {
        int i = R.id.btnAction;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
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
                        return new ProfileEmptyViewBinding(linearLayout, hyperionButtonA, imageView, textView, textView2, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ProfileEmptyViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ProfileEmptyViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.profile_empty_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

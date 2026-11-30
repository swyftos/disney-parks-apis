package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsAccessibilityInfoItemBinding implements a {
    public final ImageView detailsAccessibilityIcon;
    public final TextView detailsAccessibilityMessage;
    private final ConstraintLayout rootView;

    private PassDetailsAccessibilityInfoItemBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.rootView = constraintLayout;
        this.detailsAccessibilityIcon = imageView;
        this.detailsAccessibilityMessage = textView;
    }

    public static PassDetailsAccessibilityInfoItemBinding bind(View view) {
        int i = R.id.detailsAccessibilityIcon;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.detailsAccessibilityMessage;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new PassDetailsAccessibilityInfoItemBinding((ConstraintLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailsAccessibilityInfoItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsAccessibilityInfoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_accessibility_info_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

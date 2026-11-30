package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiVisaLabelItemBinding implements a {
    public final ImageView imageView;
    private final ConstraintLayout rootView;
    public final AppCompatTextView tvLabel;
    public final View view2;

    private DineUiVisaLabelItemBinding(ConstraintLayout constraintLayout, ImageView imageView, AppCompatTextView appCompatTextView, View view) {
        this.rootView = constraintLayout;
        this.imageView = imageView;
        this.tvLabel = appCompatTextView;
        this.view2 = view;
    }

    public static DineUiVisaLabelItemBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        View viewA;
        int i = R.id.imageView;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView == null || (appCompatTextViewA = b.a(view, (i = R.id.tv_label))) == null || (viewA = b.a(view, (i = R.id.view2))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new DineUiVisaLabelItemBinding((ConstraintLayout) view, imageView, appCompatTextViewA, viewA);
    }

    public static DineUiVisaLabelItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiVisaLabelItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_visa_label_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

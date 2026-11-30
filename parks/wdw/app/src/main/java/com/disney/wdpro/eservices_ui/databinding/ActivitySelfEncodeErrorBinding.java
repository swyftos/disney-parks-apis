package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class ActivitySelfEncodeErrorBinding implements a {
    private final ConstraintLayout rootView;
    public final AppCompatTextView seErrorAdditionalInfo;
    public final AppCompatImageView seErrorImage;
    public final AppCompatTextView seErrorInline;
    public final AppCompatTextView seErrorTitle;

    private ActivitySelfEncodeErrorBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3) {
        this.rootView = constraintLayout;
        this.seErrorAdditionalInfo = appCompatTextView;
        this.seErrorImage = appCompatImageView;
        this.seErrorInline = appCompatTextView2;
        this.seErrorTitle = appCompatTextView3;
    }

    public static ActivitySelfEncodeErrorBinding bind(View view) {
        AppCompatImageView appCompatImageViewA;
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        int i = R.id.se_error_additional_info;
        AppCompatTextView appCompatTextViewA3 = b.a(view, i);
        if (appCompatTextViewA3 == null || (appCompatImageViewA = b.a(view, (i = R.id.se_error_image))) == null || (appCompatTextViewA = b.a(view, (i = R.id.se_error_inline))) == null || (appCompatTextViewA2 = b.a(view, (i = R.id.se_error_title))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivitySelfEncodeErrorBinding((ConstraintLayout) view, appCompatTextViewA3, appCompatImageViewA, appCompatTextViewA, appCompatTextViewA2);
    }

    public static ActivitySelfEncodeErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySelfEncodeErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_self_encode_error, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

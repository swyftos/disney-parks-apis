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
public final class ActivitySelfEncodeSuccessBinding implements a {
    private final ConstraintLayout rootView;
    public final AppCompatTextView seOkDescription;
    public final AppCompatImageView seOkScanImage;
    public final AppCompatTextView seOkTitle;

    private ActivitySelfEncodeSuccessBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView2) {
        this.rootView = constraintLayout;
        this.seOkDescription = appCompatTextView;
        this.seOkScanImage = appCompatImageView;
        this.seOkTitle = appCompatTextView2;
    }

    public static ActivitySelfEncodeSuccessBinding bind(View view) {
        AppCompatImageView appCompatImageViewA;
        AppCompatTextView appCompatTextViewA;
        int i = R.id.se_ok_description;
        AppCompatTextView appCompatTextViewA2 = b.a(view, i);
        if (appCompatTextViewA2 == null || (appCompatImageViewA = b.a(view, (i = R.id.se_ok_scan_image))) == null || (appCompatTextViewA = b.a(view, (i = R.id.se_ok_title))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new ActivitySelfEncodeSuccessBinding((ConstraintLayout) view, appCompatTextViewA2, appCompatImageViewA, appCompatTextViewA);
    }

    public static ActivitySelfEncodeSuccessBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivitySelfEncodeSuccessBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_self_encode_success, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

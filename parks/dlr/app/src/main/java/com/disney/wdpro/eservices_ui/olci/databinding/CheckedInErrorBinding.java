package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckedInErrorBinding implements a {
    public final AppCompatImageView checkedInImage;
    public final AppCompatTextView checkedInTitle;
    public final AppCompatButton okButton;
    private final ConstraintLayout rootView;

    private CheckedInErrorBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatButton appCompatButton) {
        this.rootView = constraintLayout;
        this.checkedInImage = appCompatImageView;
        this.checkedInTitle = appCompatTextView;
        this.okButton = appCompatButton;
    }

    public static CheckedInErrorBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatButton appCompatButtonA;
        int i = R.id.checked_in_image;
        AppCompatImageView appCompatImageViewA = b.a(view, i);
        if (appCompatImageViewA == null || (appCompatTextViewA = b.a(view, (i = R.id.checked_in_title))) == null || (appCompatButtonA = b.a(view, (i = R.id.ok_button))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new CheckedInErrorBinding((ConstraintLayout) view, appCompatImageViewA, appCompatTextViewA, appCompatButtonA);
    }

    public static CheckedInErrorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CheckedInErrorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.checked_in_error, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

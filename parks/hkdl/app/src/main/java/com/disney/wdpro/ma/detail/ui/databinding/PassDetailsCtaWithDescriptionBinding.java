package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsCtaWithDescriptionBinding implements a {
    public final ConstraintLayout ctaContainer;
    public final TextView detailCta;
    public final TextView detailCtaDescription;
    private final ConstraintLayout rootView;

    private PassDetailsCtaWithDescriptionBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.ctaContainer = constraintLayout2;
        this.detailCta = textView;
        this.detailCtaDescription = textView2;
    }

    public static PassDetailsCtaWithDescriptionBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.detail_cta;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.detail_cta_description;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new PassDetailsCtaWithDescriptionBinding(constraintLayout, constraintLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailsCtaWithDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsCtaWithDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_cta_with_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

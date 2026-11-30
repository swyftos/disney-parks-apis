package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class AboutSectionBinding implements a {
    public final AppCompatTextView aboutDescription;
    public final AppCompatTextView aboutLearnMore;
    public final AppCompatTextView aboutSponsoredBy;
    public final AppCompatTextView aboutTitle;
    public final AppCompatImageView carFinderIcon;
    private final ConstraintLayout rootView;

    private AboutSectionBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatImageView appCompatImageView) {
        this.rootView = constraintLayout;
        this.aboutDescription = appCompatTextView;
        this.aboutLearnMore = appCompatTextView2;
        this.aboutSponsoredBy = appCompatTextView3;
        this.aboutTitle = appCompatTextView4;
        this.carFinderIcon = appCompatImageView;
    }

    public static AboutSectionBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        AppCompatTextView appCompatTextViewA3;
        AppCompatImageView appCompatImageViewA;
        int i = R.id.about_description;
        AppCompatTextView appCompatTextViewA4 = b.a(view, i);
        if (appCompatTextViewA4 == null || (appCompatTextViewA = b.a(view, (i = R.id.about_learn_more))) == null || (appCompatTextViewA2 = b.a(view, (i = R.id.about_sponsored_by))) == null || (appCompatTextViewA3 = b.a(view, (i = R.id.about_title))) == null || (appCompatImageViewA = b.a(view, (i = R.id.car_finder_icon))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new AboutSectionBinding((ConstraintLayout) view, appCompatTextViewA4, appCompatTextViewA, appCompatTextViewA2, appCompatTextViewA3, appCompatImageViewA);
    }

    public static AboutSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AboutSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.about_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

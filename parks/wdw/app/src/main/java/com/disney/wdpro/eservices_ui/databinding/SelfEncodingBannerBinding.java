package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class SelfEncodingBannerBinding implements a {
    public final AppCompatImageView bannerCloseImage;
    public final GlueTextView bannerDescription;
    public final Group bannerHeaderGroup;
    public final AppCompatImageView bannerInfoNotUrgentImage;
    public final GlueTextView bannerTitle;
    private final ConstraintLayout rootView;
    public final ConstraintLayout selfEncodingBannerContainer;

    private SelfEncodingBannerBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, GlueTextView glueTextView, Group group, AppCompatImageView appCompatImageView2, GlueTextView glueTextView2, ConstraintLayout constraintLayout2) {
        this.rootView = constraintLayout;
        this.bannerCloseImage = appCompatImageView;
        this.bannerDescription = glueTextView;
        this.bannerHeaderGroup = group;
        this.bannerInfoNotUrgentImage = appCompatImageView2;
        this.bannerTitle = glueTextView2;
        this.selfEncodingBannerContainer = constraintLayout2;
    }

    public static SelfEncodingBannerBinding bind(View view) {
        GlueTextView glueTextViewA;
        Group groupA;
        AppCompatImageView appCompatImageViewA;
        GlueTextView glueTextViewA2;
        int i = R.id.banner_close_image;
        AppCompatImageView appCompatImageViewA2 = b.a(view, i);
        if (appCompatImageViewA2 == null || (glueTextViewA = b.a(view, (i = R.id.banner_description))) == null || (groupA = b.a(view, (i = R.id.banner_header_group))) == null || (appCompatImageViewA = b.a(view, (i = R.id.banner_info_not_urgent_image))) == null || (glueTextViewA2 = b.a(view, (i = R.id.banner_title))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        return new SelfEncodingBannerBinding(constraintLayout, appCompatImageViewA2, glueTextViewA, groupA, appCompatImageViewA, glueTextViewA2, constraintLayout);
    }

    public static SelfEncodingBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelfEncodingBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.self_encoding_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

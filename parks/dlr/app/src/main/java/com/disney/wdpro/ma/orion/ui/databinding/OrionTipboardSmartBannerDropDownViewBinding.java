package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipboardSmartBannerDropDownViewBinding implements a {
    public final FrameLayout flLoadingContainer;
    public final LottieAnimationView loaderView;
    private final ConstraintLayout rootView;
    public final RecyclerView rvSmartBannerDrawer;
    public final ConstraintLayout rvSmartBannerDrawerContainer;
    public final MAWarningView warningView;

    private OrionTipboardSmartBannerDropDownViewBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, LottieAnimationView lottieAnimationView, RecyclerView recyclerView, ConstraintLayout constraintLayout2, MAWarningView mAWarningView) {
        this.rootView = constraintLayout;
        this.flLoadingContainer = frameLayout;
        this.loaderView = lottieAnimationView;
        this.rvSmartBannerDrawer = recyclerView;
        this.rvSmartBannerDrawerContainer = constraintLayout2;
        this.warningView = mAWarningView;
    }

    public static OrionTipboardSmartBannerDropDownViewBinding bind(View view) {
        LottieAnimationView lottieAnimationViewA;
        RecyclerView recyclerViewA;
        int i = R.id.flLoadingContainer;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (lottieAnimationViewA = b.a(view, (i = R.id.loaderView))) != null && (recyclerViewA = b.a(view, (i = R.id.rvSmartBannerDrawer))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.warningView;
            MAWarningView mAWarningViewA = b.a(view, i);
            if (mAWarningViewA != null) {
                return new OrionTipboardSmartBannerDropDownViewBinding(constraintLayout, frameLayout, lottieAnimationViewA, recyclerViewA, constraintLayout, mAWarningViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionTipboardSmartBannerDropDownViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardSmartBannerDropDownViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_smart_banner_drop_down_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

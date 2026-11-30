package com.disney.wdpro.tangram_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.media_player_lib.banner.SimpleBanner;
import com.disney.wdpro.tangram_ui.R;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ViewProgressBannerLayoutBinding implements ViewBinding {
    public final SimpleBanner banner;
    public final MaterialCardView bannerCard;
    public final LinearLayoutCompat header;
    public final ViewTitleSubtitleCellBinding headerInclude;
    private final ConstraintLayout rootView;

    private ViewProgressBannerLayoutBinding(ConstraintLayout constraintLayout, SimpleBanner simpleBanner, MaterialCardView materialCardView, LinearLayoutCompat linearLayoutCompat, ViewTitleSubtitleCellBinding viewTitleSubtitleCellBinding) {
        this.rootView = constraintLayout;
        this.banner = simpleBanner;
        this.bannerCard = materialCardView;
        this.header = linearLayoutCompat;
        this.headerInclude = viewTitleSubtitleCellBinding;
    }

    public static ViewProgressBannerLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.banner;
        SimpleBanner simpleBanner = (SimpleBanner) ViewBindings.findChildViewById(view, i);
        if (simpleBanner != null) {
            i = R.id.banner_card;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view, i);
            if (materialCardView != null) {
                i = R.id.header;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                if (linearLayoutCompat != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.headerInclude))) != null) {
                    return new ViewProgressBannerLayoutBinding((ConstraintLayout) view, simpleBanner, materialCardView, linearLayoutCompat, ViewTitleSubtitleCellBinding.bind(viewFindChildViewById));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewProgressBannerLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewProgressBannerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_progress_banner_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.controller.gravity.GravityImageAgency;
import com.disney.wdpro.media_player_lib.databinding.CarouselImageBannerBinding;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CarouselImageViewHolder extends RecyclerView.ViewHolder implements IViewHolder, GravityImageAgency {
    private CarouselImageBannerBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselImageViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        CarouselImageBannerBinding carouselImageBannerBindingBind = CarouselImageBannerBinding.bind(itemView);
        Intrinsics.checkNotNullExpressionValue(carouselImageBannerBindingBind, "bind(...)");
        this.viewBinding = carouselImageBannerBindingBind;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder
    public void bindView(Context context, BannerDataBean data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        String accessibilityBackground = data.getAccessibilityBackground();
        if (accessibilityBackground != null) {
            AccessibilityUtil.setAccessibilityDelegate(this.itemView, accessibilityBackground, "");
        }
        this.viewBinding.backImageview.setVisibility(data.getCoverOut() == null ? 8 : 0);
        Object coverOut = data.getCoverOut();
        if (coverOut != null) {
            AppCompatImageView backImageview = this.viewBinding.backImageview;
            Intrinsics.checkNotNullExpressionValue(backImageview, "backImageview");
            GlideUtilKt.loadUriWithDisneyStyle$default(backImageview, coverOut, null, 2, null);
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.gravity.GravityImageAgency
    public List images() {
        return CollectionsKt.emptyList();
    }
}

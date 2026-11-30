package com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.controller.gravity.GravityImageAgency;
import com.disney.wdpro.media_player_lib.databinding.BannerGravityImageBinding;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import com.disney.wdpro.support.views.gravity_rotation.imp.GravityRotationImageView;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GravityImageViewHolder extends RecyclerView.ViewHolder implements IViewHolder, GravityImageAgency {
    private BannerGravityImageBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GravityImageViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        BannerGravityImageBinding bannerGravityImageBindingBind = BannerGravityImageBinding.bind(itemView);
        Intrinsics.checkNotNullExpressionValue(bannerGravityImageBindingBind, "bind(...)");
        this.viewBinding = bannerGravityImageBindingBind;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder
    public void bindView(Context context, BannerDataBean data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        String accessibilityBackground = data.getAccessibilityBackground();
        if (accessibilityBackground != null) {
            AccessibilityUtil.setAccessibilityDelegate(this.itemView, accessibilityBackground, "");
        }
        Object intOrNull = StringsKt.toIntOrNull(data.getUrl());
        if (intOrNull == null) {
            intOrNull = data.getUrl();
        }
        GravityRotationImageView backImageview = this.viewBinding.backImageview;
        Intrinsics.checkNotNullExpressionValue(backImageview, "backImageview");
        GlideUtilKt.loadUriWithDisneyStyle$default(backImageview, intOrNull, null, 2, null);
        if (data.getCoverOut() == null) {
            this.viewBinding.backImageview.setMaxMovingRangeX(0);
            this.viewBinding.backImageview.setMaxMovingRangeY(0);
        }
    }

    @Override // com.disney.wdpro.media_player_lib.banner.controller.gravity.GravityImageAgency
    public List images() {
        return CollectionsKt.listOf(this.viewBinding.backImageview);
    }
}

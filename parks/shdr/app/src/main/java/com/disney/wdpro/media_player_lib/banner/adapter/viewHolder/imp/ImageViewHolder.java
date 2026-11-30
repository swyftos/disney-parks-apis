package com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.imp;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.support.util.glide.GlideUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ImageViewHolder extends RecyclerView.ViewHolder implements IViewHolder {
    private ImageView imageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.imageView = (ImageView) itemView;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder
    public void bindView(Context context, BannerDataBean data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        GlideUtilKt.loadUriWithDisneyStyle$default(this.imageView, data.getValidUrl(), null, 2, null);
    }
}

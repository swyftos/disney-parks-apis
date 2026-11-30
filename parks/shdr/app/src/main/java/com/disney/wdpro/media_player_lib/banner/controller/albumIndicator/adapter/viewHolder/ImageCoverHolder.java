package com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.viewHolder;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.AlbumHelper;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.data.AlbumViewData;
import com.google.android.material.imageview.ShapeableImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ImageCoverHolder extends RecyclerView.ViewHolder implements IViewHolder {
    private final ShapeableImageView imageView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCoverHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R$id.cover_img);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.imageView = (ShapeableImageView) viewFindViewById;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.adapter.viewHolder.IViewHolder
    public void bindView(Context context, AlbumViewData data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        AlbumHelper.initCover(this.imageView, data);
    }
}

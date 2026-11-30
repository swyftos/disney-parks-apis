package com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import com.bumptech.glide.Glide;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.data.AlbumViewData;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.google.android.material.imageview.ShapeableImageView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AlbumHelper {
    public static final AlbumHelper INSTANCE = new AlbumHelper();

    private AlbumHelper() {
    }

    public static final void initCover(ShapeableImageView imageView, AlbumViewData viewData) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(viewData, "viewData");
        Glide.with(imageView).load(viewData.getCover()).into(imageView);
        imageView.setStrokeWidth(viewData.getSelected() ? ViewExtensionKt.getToPx(3) : 0.0f);
        if (viewData.getType() != BannerMediaType.VIDEO) {
            return;
        }
        Drawable foreground = imageView.getForeground();
        LevelListDrawable levelListDrawable = foreground instanceof LevelListDrawable ? (LevelListDrawable) foreground : null;
        if (levelListDrawable != null) {
            levelListDrawable.setLevel(viewData.getIconLevel());
        }
    }
}

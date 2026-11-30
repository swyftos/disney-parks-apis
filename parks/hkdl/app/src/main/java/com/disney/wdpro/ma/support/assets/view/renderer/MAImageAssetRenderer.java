package com.disney.wdpro.ma.support.assets.view.renderer;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "", "drawImage", "", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "imageView", "Landroid/widget/ImageView;", "placeholder", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface MAImageAssetRenderer {

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void drawImage$default(MAImageAssetRenderer mAImageAssetRenderer, MAAssetType.MAImageAsset mAImageAsset, ImageView imageView, MADrawable mADrawable, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImage");
        }
        if ((i & 4) != 0) {
            mADrawable = null;
        }
        mAImageAssetRenderer.drawImage(mAImageAsset, imageView, mADrawable);
    }

    void drawImage(MAAssetType.MAImageAsset imageAsset, ImageView imageView, MADrawable placeholder);
}

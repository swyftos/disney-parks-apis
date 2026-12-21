package com.disney.wdpro.ma.support.assets.view.renderer;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAImageAssetRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultImageAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "drawImage", "", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "imageView", "Landroid/widget/ImageView;", "placeholder", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MADefaultImageAssetRenderer implements MAImageAssetRenderer {
    private final MAImageLoader imageLoader;

    public MADefaultImageAssetRenderer(MAImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.imageLoader = imageLoader;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MAImageAssetRenderer
    public void drawImage(MAAssetType.MAImageAsset imageAsset, ImageView imageView, MADrawable placeholder) throws NoWhenBranchMatchedException {
        MAImageAssetType imageType;
        Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setVisibility(0);
        if ((imageAsset.getImageType() instanceof MAImageAssetType.MAImageUrl) && placeholder != null) {
            if (placeholder instanceof MADrawable.MADrawableRes) {
                imageType = new MAImageAssetType.MAImageUrl(((MAImageAssetType.MAImageUrl) imageAsset.getImageType()).getUrl(), Integer.valueOf(((MADrawable.MADrawableRes) placeholder).getResourceId()), null, null, 12, null);
            } else {
                if (!(placeholder instanceof MADrawable.MADrawableSpecWrapper)) {
                    throw new NoWhenBranchMatchedException();
                }
                imageType = new MAImageAssetType.MAImageUrl(((MAImageAssetType.MAImageUrl) imageAsset.getImageType()).getUrl(), null, null, ((MADrawable.MADrawableSpecWrapper) placeholder).getDrawableSpec(), 6, null);
            }
        } else {
            imageType = imageAsset.getImageType();
        }
        this.imageLoader.load(imageType, imageView, imageAsset.getCropStrategy());
    }
}

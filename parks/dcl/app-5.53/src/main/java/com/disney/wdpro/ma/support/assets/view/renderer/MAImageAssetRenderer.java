package com.disney.wdpro.ma.support.assets.view.renderer;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MADrawable;
import kotlin.Metadata;

/* JADX INFO: compiled from: MAImageAssetRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "", "drawImage", "", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "imageView", "Landroid/widget/ImageView;", "placeholder", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MAImageAssetRenderer {
    void drawImage(MAAssetType.MAImageAsset imageAsset, ImageView imageView, MADrawable placeholder);
}

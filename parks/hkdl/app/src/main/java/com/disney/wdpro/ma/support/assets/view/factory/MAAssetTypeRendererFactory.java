package com.disney.wdpro.ma.support.assets.view.factory;

import com.disney.wdpro.ma.support.assets.view.renderer.MAImageAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "", "createImageRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "createLottieRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "createVideoRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public interface MAAssetTypeRendererFactory {
    MAImageAssetRenderer createImageRenderer();

    MALottieAssetRenderer createLottieRenderer();

    MAVideoAssetRenderer createVideoRenderer();
}

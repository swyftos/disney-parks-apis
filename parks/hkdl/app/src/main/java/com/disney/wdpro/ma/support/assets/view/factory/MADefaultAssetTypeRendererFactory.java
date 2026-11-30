package com.disney.wdpro.ma.support.assets.view.factory;

import com.disney.wdpro.ma.support.assets.view.di.MAAssetViewImageRendererLoader;
import com.disney.wdpro.ma.support.assets.view.renderer.MADefaultImageAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MADefaultLottieAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MADefaultVideoAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MAImageAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.google.ar.core.ImageMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "Lqm/n;", "crashHelper", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "crossFadeAnimator", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;Lqm/n;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "createImageRenderer", "()Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "createLottieRenderer", "()Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "createVideoRenderer", "()Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Lqm/n;", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "ma-assets_release"}, k = 1, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
public final class MADefaultAssetTypeRendererFactory implements MAAssetTypeRendererFactory {
    private final n crashHelper;
    private final MACrossFadeAnimator crossFadeAnimator;
    private final MAImageLoader imageLoader;

    @Inject
    public MADefaultAssetTypeRendererFactory(@MAAssetViewImageRendererLoader MAImageLoader mAImageLoader, n nVar, MACrossFadeAnimator mACrossFadeAnimator) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mACrossFadeAnimator, "crossFadeAnimator");
        this.imageLoader = mAImageLoader;
        this.crashHelper = nVar;
        this.crossFadeAnimator = mACrossFadeAnimator;
    }

    @Override // com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory
    public MAImageAssetRenderer createImageRenderer() {
        return new MADefaultImageAssetRenderer(this.imageLoader);
    }

    @Override // com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory
    public MALottieAssetRenderer createLottieRenderer() {
        return new MADefaultLottieAssetRenderer(this.crashHelper, this.crossFadeAnimator);
    }

    @Override // com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory
    public MAVideoAssetRenderer createVideoRenderer() {
        return new MADefaultVideoAssetRenderer(this.crashHelper, this.crossFadeAnimator);
    }
}

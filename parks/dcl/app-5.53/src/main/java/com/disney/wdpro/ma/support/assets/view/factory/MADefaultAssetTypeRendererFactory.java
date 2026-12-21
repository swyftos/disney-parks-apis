package com.disney.wdpro.ma.support.assets.view.factory;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.ma.support.assets.view.renderer.MADefaultImageAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MADefaultLottieAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MADefaultVideoAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MAImageAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer;
import com.disney.wdpro.ma.support.core.graphics.MACrossFadeAnimator;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAAssetTypeRendererFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/factory/MADefaultAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "crashHelper", "Lcom/disney/wdpro/analytics/CrashHelper;", "crossFadeAnimator", "Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;Lcom/disney/wdpro/analytics/CrashHelper;Lcom/disney/wdpro/ma/support/core/graphics/MACrossFadeAnimator;)V", "createImageRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "createLottieRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "createVideoRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MADefaultAssetTypeRendererFactory implements MAAssetTypeRendererFactory {
    private final CrashHelper crashHelper;
    private final MACrossFadeAnimator crossFadeAnimator;
    private final MAImageLoader imageLoader;

    @Inject
    public MADefaultAssetTypeRendererFactory(MAImageLoader imageLoader, CrashHelper crashHelper, MACrossFadeAnimator crossFadeAnimator) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(crossFadeAnimator, "crossFadeAnimator");
        this.imageLoader = imageLoader;
        this.crashHelper = crashHelper;
        this.crossFadeAnimator = crossFadeAnimator;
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

package com.disney.wdpro.ma.support.assets.view.renderer;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageLoader;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/renderer/MADefaultImageAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "drawImage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "imageView", "Landroid/widget/ImageView;", "placeholder", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADefaultImageAssetRenderer implements MAImageAssetRenderer {

    @NotNull
    private final MAImageLoader imageLoader;

    public MADefaultImageAssetRenderer(@NotNull MAImageLoader mAImageLoader) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "imageLoader");
        this.imageLoader = mAImageLoader;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.support.assets.view.renderer.MAImageAssetRenderer
    public void drawImage(@NotNull MAAssetType.MAImageAsset imageAsset, @NotNull ImageView imageView, @Nullable MADrawable placeholder) throws NoWhenBranchMatchedException {
        MAImageAssetType.MAImageUrl imageType;
        Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setVisibility(0);
        if (!(imageAsset.getImageType() instanceof MAImageAssetType.MAImageUrl) || placeholder == null) {
            imageType = imageAsset.getImageType();
        } else if (placeholder instanceof MADrawable.MADrawableRes) {
            imageType = new MAImageAssetType.MAImageUrl(imageAsset.getImageType().getUrl(), Integer.valueOf(((MADrawable.MADrawableRes) placeholder).getResourceId()), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null);
        } else {
            if (!(placeholder instanceof MADrawable.MADrawableSpecWrapper)) {
                throw new NoWhenBranchMatchedException();
            }
            imageType = new MAImageAssetType.MAImageUrl(imageAsset.getImageType().getUrl(), (Integer) null, (Float) null, ((MADrawable.MADrawableSpecWrapper) placeholder).getDrawableSpec(), 6, (DefaultConstructorMarker) null);
        }
        this.imageLoader.load(imageType, imageView, imageAsset.getCropStrategy());
    }
}

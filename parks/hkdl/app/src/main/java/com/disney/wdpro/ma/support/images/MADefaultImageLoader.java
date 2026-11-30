package com.disney.wdpro.ma.support.images;

import android.widget.ImageView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.peptasia.MAImagePeptasiaLoader;
import com.disney.wdpro.ma.support.images.resource.MAResourceLoader;
import com.disney.wdpro.ma.support.images.url.MAImageUrlLoader;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageUrlLoader", "Lcom/disney/wdpro/ma/support/images/url/MAImageUrlLoader;", "resourceImageLoader", "Lcom/disney/wdpro/ma/support/images/resource/MAResourceLoader;", "peptasiaLoader", "Lcom/disney/wdpro/ma/support/images/peptasia/MAImagePeptasiaLoader;", "<init>", "(Lcom/disney/wdpro/ma/support/images/url/MAImageUrlLoader;Lcom/disney/wdpro/ma/support/images/resource/MAResourceLoader;Lcom/disney/wdpro/ma/support/images/peptasia/MAImagePeptasiaLoader;)V", "load", MMEConstants.EMPTY, "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MADefaultImageLoader implements MAImageLoader {
    private final MAImageUrlLoader imageUrlLoader;
    private final MAImagePeptasiaLoader peptasiaLoader;
    private final MAResourceLoader resourceImageLoader;

    @Inject
    public MADefaultImageLoader(MAImageUrlLoader mAImageUrlLoader, MAResourceLoader mAResourceLoader, MAImagePeptasiaLoader mAImagePeptasiaLoader) {
        Intrinsics.checkNotNullParameter(mAImageUrlLoader, "imageUrlLoader");
        Intrinsics.checkNotNullParameter(mAResourceLoader, "resourceImageLoader");
        Intrinsics.checkNotNullParameter(mAImagePeptasiaLoader, "peptasiaLoader");
        this.imageUrlLoader = mAImageUrlLoader;
        this.resourceImageLoader = mAResourceLoader;
        this.peptasiaLoader = mAImagePeptasiaLoader;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.support.images.MAImageLoader
    public void load(MAImageAssetType imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        if (imageAssetType instanceof MAImageAssetType.MAImageUrl) {
            this.imageUrlLoader.load((MAImageAssetType.MAImageUrl) imageAssetType, imageView, cropStrategy);
        } else if (imageAssetType instanceof MAImageAssetType.MAResourceImage) {
            this.resourceImageLoader.load((MAImageAssetType.MAResourceImage) imageAssetType, imageView, cropStrategy);
        } else {
            if (!(imageAssetType instanceof MAImageAssetType.MAPeptasiaIcon)) {
                throw new NoWhenBranchMatchedException();
            }
            this.peptasiaLoader.load((MAImageAssetType.MAPeptasiaIcon) imageAssetType, imageView, cropStrategy);
        }
    }
}

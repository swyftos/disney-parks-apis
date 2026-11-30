package com.disney.wdpro.ma.support.images;

import android.widget.ImageView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/images/MAImageLoader;", MMEConstants.EMPTY, "load", MMEConstants.EMPTY, "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface MAImageLoader {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void load$default(MAImageLoader mAImageLoader, MAImageAssetType mAImageAssetType, ImageView imageView, MAImageCropStrategy mAImageCropStrategy, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i & 4) != 0) {
            mAImageCropStrategy = MAImageCropStrategy.NONE;
        }
        mAImageLoader.load(mAImageAssetType, imageView, mAImageCropStrategy);
    }

    void load(MAImageAssetType imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy);
}

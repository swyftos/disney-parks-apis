package com.disney.wdpro.ma.support.images.resource;

import android.widget.ImageView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions;
import com.squareup.picasso.c0;
import com.squareup.picasso.v;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/images/resource/MAResourceLoader;", "Lcom/disney/wdpro/ma/support/images/picasso/MAPicassoRequestCreatorExtensions;", "<init>", "()V", "load", MMEConstants.EMPTY, "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAResourceLoader implements MAPicassoRequestCreatorExtensions {
    @Inject
    public MAResourceLoader() {
    }

    @Override // com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions
    public /* bridge */ void into(c0 c0Var, ImageView imageView, MAImageCropStrategy mAImageCropStrategy) {
        super.into(c0Var, imageView, mAImageCropStrategy);
    }

    public final void load(MAImageAssetType.MAResourceImage imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy) {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        if (imageAssetType.getSizeInDp() != null) {
            imageView.getLayoutParams().height = b0.d(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
            imageView.getLayoutParams().width = b0.d(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
        }
        c0 c0VarJ = v.h().j(imageAssetType.getResourceId());
        Intrinsics.checkNotNullExpressionValue(c0VarJ, "load(...)");
        into(c0VarJ, imageView, cropStrategy);
    }
}

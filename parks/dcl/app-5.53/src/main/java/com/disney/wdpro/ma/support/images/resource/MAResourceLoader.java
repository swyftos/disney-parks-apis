package com.disney.wdpro.ma.support.images.resource;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions;
import com.disney.wdpro.support.util.ViewUtil;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAResourceLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/images/resource/MAResourceLoader;", "Lcom/disney/wdpro/ma/support/images/picasso/MAPicassoRequestCreatorExtensions;", "()V", "load", "", "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAResourceLoader implements MAPicassoRequestCreatorExtensions {
    @Inject
    public MAResourceLoader() {
    }

    public void into(RequestCreator requestCreator, ImageView imageView, MAImageCropStrategy mAImageCropStrategy) {
        MAPicassoRequestCreatorExtensions.DefaultImpls.into(this, requestCreator, imageView, mAImageCropStrategy);
    }

    public final void load(MAImageAssetType.MAResourceImage imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy) {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        if (imageAssetType.getSizeInDp() != null) {
            imageView.getLayoutParams().height = ViewUtil.convertDpToPixel(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
            imageView.getLayoutParams().width = ViewUtil.convertDpToPixel(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
        }
        RequestCreator requestCreatorLoad = Picasso.get().load(imageAssetType.getResourceId());
        Intrinsics.checkNotNullExpressionValue(requestCreatorLoad, "get().load(imageAssetType.resourceId)");
        into(requestCreatorLoad, imageView, cropStrategy);
    }
}

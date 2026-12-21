package com.disney.wdpro.ma.support.images.url;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions;
import com.disney.wdpro.support.util.ViewUtil;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAImageUrlLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/support/images/url/MAImageUrlLoader;", "Lcom/disney/wdpro/ma/support/images/picasso/MAPicassoRequestCreatorExtensions;", "drawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "load", "", "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAImageUrlLoader implements MAPicassoRequestCreatorExtensions {
    private final MADrawableFactoryProvider drawableFactory;

    @Inject
    public MAImageUrlLoader(MADrawableFactoryProvider drawableFactory) {
        Intrinsics.checkNotNullParameter(drawableFactory, "drawableFactory");
        this.drawableFactory = drawableFactory;
    }

    public void into(RequestCreator requestCreator, ImageView imageView, MAImageCropStrategy mAImageCropStrategy) {
        MAPicassoRequestCreatorExtensions.DefaultImpls.into(this, requestCreator, imageView, mAImageCropStrategy);
    }

    public final void load(MAImageAssetType.MAImageUrl imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy) {
        Drawable drawableCreate;
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        RequestCreator requestCreator = Picasso.get().load(imageAssetType.getUrl());
        if (imageAssetType.getPlaceholderResId() != null) {
            requestCreator = requestCreator.placeholder(imageAssetType.getPlaceholderResId().intValue());
        } else if (imageAssetType.getPlaceholderSpec() != null && (drawableCreate = this.drawableFactory.create(imageAssetType.getPlaceholderSpec())) != null) {
            requestCreator.placeholder(drawableCreate);
        }
        if (imageAssetType.getSizeInDp() != null) {
            int iConvertDpToPixel = ViewUtil.convertDpToPixel(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
            requestCreator = requestCreator.resize(iConvertDpToPixel, iConvertDpToPixel);
        }
        Intrinsics.checkNotNullExpressionValue(requestCreator, "requestCreator");
        into(requestCreator, imageView, cropStrategy);
    }
}

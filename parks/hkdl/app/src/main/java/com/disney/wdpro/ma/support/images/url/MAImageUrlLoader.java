package com.disney.wdpro.ma.support.images.url;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions;
import com.squareup.picasso.c0;
import com.squareup.picasso.v;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/images/url/MAImageUrlLoader;", "Lcom/disney/wdpro/ma/support/images/picasso/MAPicassoRequestCreatorExtensions;", "drawableFactory", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "load", MMEConstants.EMPTY, "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAImageUrl;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAImageUrlLoader implements MAPicassoRequestCreatorExtensions {
    private final MADrawableFactoryProvider drawableFactory;

    @Inject
    public MAImageUrlLoader(MADrawableFactoryProvider mADrawableFactoryProvider) {
        Intrinsics.checkNotNullParameter(mADrawableFactoryProvider, "drawableFactory");
        this.drawableFactory = mADrawableFactoryProvider;
    }

    @Override // com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions
    public /* bridge */ void into(c0 c0Var, ImageView imageView, MAImageCropStrategy mAImageCropStrategy) {
        super.into(c0Var, imageView, mAImageCropStrategy);
    }

    public final void load(MAImageAssetType.MAImageUrl imageAssetType, ImageView imageView, MAImageCropStrategy cropStrategy) {
        Drawable drawableCreate;
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        c0 c0VarL = v.h().l(imageAssetType.getUrl());
        if (imageAssetType.getPlaceholderResId() != null) {
            c0VarL = c0VarL.o(imageAssetType.getPlaceholderResId().intValue());
        } else if (imageAssetType.getPlaceholderSpec() != null && (drawableCreate = this.drawableFactory.create(imageAssetType.getPlaceholderSpec())) != null) {
            c0VarL.p(drawableCreate);
        }
        if (imageAssetType.getSizeInDp() != null) {
            int iD = b0.d(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
            c0VarL = c0VarL.q(iD, iD);
        }
        Intrinsics.checkNotNullExpressionValue(c0VarL, "element");
        into(c0VarL, imageView, cropStrategy);
    }
}

package com.disney.wdpro.ma.support.images.resource;

import android.widget.ImageView;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions;
import com.disney.wdpro.support.util.f0;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/images/resource/MAResourceLoader;", "Lcom/disney/wdpro/ma/support/images/picasso/MAPicassoRequestCreatorExtensions;", "<init>", "()V", "load", "", "imageAssetType", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType$MAResourceImage;", "imageView", "Landroid/widget/ImageView;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAResourceLoader implements MAPicassoRequestCreatorExtensions {
    @Inject
    public MAResourceLoader() {
    }

    @Override // com.disney.wdpro.ma.support.images.picasso.MAPicassoRequestCreatorExtensions
    public /* bridge */ void into(@NotNull RequestCreator requestCreator, @NotNull ImageView imageView, @NotNull MAImageCropStrategy mAImageCropStrategy) {
        super.into(requestCreator, imageView, mAImageCropStrategy);
    }

    public final void load(@NotNull MAImageAssetType.MAResourceImage imageAssetType, @NotNull ImageView imageView, @NotNull MAImageCropStrategy cropStrategy) {
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(cropStrategy, "cropStrategy");
        if (imageAssetType.getSizeInDp() != null) {
            imageView.getLayoutParams().height = f0.f(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
            imageView.getLayoutParams().width = f0.f(imageAssetType.getSizeInDp().floatValue(), imageView.getContext());
        }
        RequestCreator requestCreatorLoad = Picasso.get().load(imageAssetType.getResourceId());
        Intrinsics.checkNotNullExpressionValue(requestCreatorLoad, "load(...)");
        into(requestCreatorLoad, imageView, cropStrategy);
    }
}

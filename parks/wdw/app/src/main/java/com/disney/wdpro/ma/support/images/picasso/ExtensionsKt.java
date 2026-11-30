package com.disney.wdpro.ma.support.images.picasso;

import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.support.util.g;
import com.squareup.picasso.RequestCreator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0004"}, d2 = {"addImageCrop", "Lcom/squareup/picasso/RequestCreator;", "cropStrategy", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "ma-images_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAImageCropStrategy.values().length];
            try {
                iArr[MAImageCropStrategy.CIRCULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Deprecated(message = "This method doesn't offer the ability to cover the other two crop strategies supported by MAImageCropStrategy. Please use RequestCreator.into", replaceWith = @ReplaceWith(expression = "into(imageView, cropStrategy)", imports = {"com.disney.wdpro.ma.support.images.picasso.into"}))
    @NotNull
    public static final RequestCreator addImageCrop(@NotNull RequestCreator requestCreator, @NotNull MAImageCropStrategy mAImageCropStrategy) {
        Intrinsics.checkNotNullParameter(requestCreator, "<this>");
        Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
        if (WhenMappings.$EnumSwitchMapping$0[mAImageCropStrategy.ordinal()] != 1) {
            return requestCreator;
        }
        RequestCreator requestCreatorTransform = requestCreator.transform(new g());
        Intrinsics.checkNotNullExpressionValue(requestCreatorTransform, "transform(...)");
        return requestCreatorTransform;
    }
}

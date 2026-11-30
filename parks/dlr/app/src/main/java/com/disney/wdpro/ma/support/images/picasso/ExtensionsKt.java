package com.disney.wdpro.ma.support.images.picasso;

import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.support.util.f;
import com.squareup.picasso.c0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/squareup/picasso/c0;", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", "addImageCrop", "(Lcom/squareup/picasso/c0;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)Lcom/squareup/picasso/c0;", "ma-images_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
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
    public static final c0 addImageCrop(@NotNull c0 c0Var, @NotNull MAImageCropStrategy mAImageCropStrategy) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
        if (WhenMappings.$EnumSwitchMapping$0[mAImageCropStrategy.ordinal()] != 1) {
            return c0Var;
        }
        c0 c0VarU = c0Var.u(new f());
        Intrinsics.checkNotNullExpressionValue(c0VarU, "transform(...)");
        return c0VarU;
    }
}

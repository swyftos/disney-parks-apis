package com.disney.wdpro.ma.orion.ui.experiences.helper;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\tJ'\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "", "<init>", "()V", "getPeptasiaIconWithColor", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "colorInt", "", "getPeptasiaIconWithColorAndSize", "hexColorCode", "", "size", "", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/Float;)Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomAssetColorHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAssetColorHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class CustomAssetColorHelper {
    public static final int $stable = 0;

    @Inject
    public CustomAssetColorHelper() {
    }

    @NotNull
    public final MAAssetType.MAImageAsset getPeptasiaIconWithColor(@Nullable MAAssetType assetType, int colorInt) {
        if (assetType instanceof MAAssetType.MAImageAsset) {
            MAAssetType.MAImageAsset mAImageAsset = (MAAssetType.MAImageAsset) assetType;
            if (mAImageAsset.getImageType() instanceof MAImageAssetType.MAPeptasiaIcon) {
                MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset.getImageType();
                Intrinsics.checkNotNull(imageType, "null cannot be cast to non-null type com.disney.wdpro.ma.support.images.MAImageAssetType.MAPeptasiaIcon");
                return new MAAssetType.MAImageAsset(MAImageAssetType.MAPeptasiaIcon.copy$default(imageType, (String) null, 0.0f, new MAColorType.MAResourceColor(colorInt), 3, (Object) null), mAImageAsset.getCropStrategy());
            }
        }
        return OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
    }

    @NotNull
    public final MAAssetType.MAImageAsset getPeptasiaIconWithColorAndSize(@NotNull MAAssetType assetType, @Nullable String hexColorCode, @Nullable Float size) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        if (assetType instanceof MAAssetType.MAImageAsset) {
            MAAssetType.MAImageAsset mAImageAsset = (MAAssetType.MAImageAsset) assetType;
            if (mAImageAsset.getImageType() instanceof MAImageAssetType.MAPeptasiaIcon) {
                MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset.getImageType();
                Intrinsics.checkNotNull(imageType, "null cannot be cast to non-null type com.disney.wdpro.ma.support.images.MAImageAssetType.MAPeptasiaIcon");
                MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = imageType;
                return new MAAssetType.MAImageAsset(MAImageAssetType.MAPeptasiaIcon.copy$default(mAPeptasiaIcon, (String) null, size != null ? size.floatValue() : mAPeptasiaIcon.getSize(), hexColorCode != null ? new MAColorType.MAHexColor(hexColorCode) : mAPeptasiaIcon.getColorType(), 1, (Object) null), mAImageAsset.getCropStrategy());
            }
        }
        return OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
    }
}

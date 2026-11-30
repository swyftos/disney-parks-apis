package com.disney.wdpro.ma.support.list_ui.adapter.config;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.view_commons.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0004*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"applyImageConfig", "", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "config", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getMAImageConfig", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "usesAdmissionTypeIcons", "", "ma-list-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MAImageConfigKt {
    public static final void applyImageConfig(@NotNull MAAssetView mAAssetView, @NotNull MAImageConfig mAImageConfig) {
        Intrinsics.checkNotNullParameter(mAAssetView, "<this>");
        Intrinsics.checkNotNullParameter(mAImageConfig, "config");
        mAAssetView.drawAsset(mAImageConfig.getImageAssetType());
        int dimensionPixelSize = mAAssetView.getResources().getDimensionPixelSize(mAImageConfig.getImageSizeDp());
        mAAssetView.getLayoutParams().height = dimensionPixelSize;
        mAAssetView.getLayoutParams().width = dimensionPixelSize;
        mAAssetView.setVisibility(mAImageConfig.getVisibility());
    }

    @NotNull
    public static final MAImageConfig getMAImageConfig(@NotNull MAAssetType mAAssetType, boolean z) {
        Intrinsics.checkNotNullParameter(mAAssetType, "<this>");
        if (z) {
            if (mAAssetType instanceof MAAssetType.MAImageAsset) {
                mAAssetType = MAAssetType.MAImageAsset.copy$default((MAAssetType.MAImageAsset) mAAssetType, (MAImageAssetType) null, MAImageCropStrategy.NONE, 1, (Object) null);
            }
            return new MAImageConfig(mAAssetType, R.dimen.ma_admission_icon_size, 0, 4, null);
        }
        if (mAAssetType instanceof MAAssetType.MAImageAsset) {
            mAAssetType = MAAssetType.MAImageAsset.copy$default((MAAssetType.MAImageAsset) mAAssetType, (MAImageAssetType) null, MAImageCropStrategy.CIRCULAR, 1, (Object) null);
        }
        return new MAImageConfig(mAAssetType, R.dimen.ma_character_avatar_size, 0, 4, null);
    }
}

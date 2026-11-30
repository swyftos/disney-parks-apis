package com.disney.wdpro.ma.orion.compose.ui.confirm;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "accessibilityText", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getImageAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAccessibilityText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAConfirmationImageLottieModel {
    public static final int $stable = 8;

    @NotNull
    private final String accessibilityText;

    @NotNull
    private final MAAssetType imageAsset;

    public MAConfirmationImageLottieModel(@NotNull MAAssetType mAAssetType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAsset");
        Intrinsics.checkNotNullParameter(str, "accessibilityText");
        this.imageAsset = mAAssetType;
        this.accessibilityText = str;
    }

    public static /* synthetic */ MAConfirmationImageLottieModel copy$default(MAConfirmationImageLottieModel mAConfirmationImageLottieModel, MAAssetType mAAssetType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAConfirmationImageLottieModel.imageAsset;
        }
        if ((i & 2) != 0) {
            str = mAConfirmationImageLottieModel.accessibilityText;
        }
        return mAConfirmationImageLottieModel.copy(mAAssetType, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getImageAsset() {
        return this.imageAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final MAConfirmationImageLottieModel copy(@NotNull MAAssetType imageAsset, @NotNull String accessibilityText) {
        Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        return new MAConfirmationImageLottieModel(imageAsset, accessibilityText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAConfirmationImageLottieModel)) {
            return false;
        }
        MAConfirmationImageLottieModel mAConfirmationImageLottieModel = (MAConfirmationImageLottieModel) other;
        return Intrinsics.areEqual(this.imageAsset, mAConfirmationImageLottieModel.imageAsset) && Intrinsics.areEqual(this.accessibilityText, mAConfirmationImageLottieModel.accessibilityText);
    }

    @NotNull
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final MAAssetType getImageAsset() {
        return this.imageAsset;
    }

    public int hashCode() {
        return (this.imageAsset.hashCode() * 31) + this.accessibilityText.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAConfirmationImageLottieModel(imageAsset=" + this.imageAsset + ", accessibilityText=" + this.accessibilityText + ")";
    }
}

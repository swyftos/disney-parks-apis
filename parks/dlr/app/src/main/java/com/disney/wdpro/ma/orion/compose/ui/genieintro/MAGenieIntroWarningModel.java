package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWarningModel;", "", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroWarningModel {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType assetType;

    @NotNull
    private final TextWithAccessibility textWithAccessibility;

    public MAGenieIntroWarningModel(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        this.assetType = mAAssetType;
        this.textWithAccessibility = textWithAccessibility;
    }

    public static /* synthetic */ MAGenieIntroWarningModel copy$default(MAGenieIntroWarningModel mAGenieIntroWarningModel, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAGenieIntroWarningModel.assetType;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mAGenieIntroWarningModel.textWithAccessibility;
        }
        return mAGenieIntroWarningModel.copy(mAAssetType, textWithAccessibility);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    @NotNull
    public final MAGenieIntroWarningModel copy(@NotNull MAAssetType assetType, @NotNull TextWithAccessibility textWithAccessibility) {
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        return new MAGenieIntroWarningModel(assetType, textWithAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroWarningModel)) {
            return false;
        }
        MAGenieIntroWarningModel mAGenieIntroWarningModel = (MAGenieIntroWarningModel) other;
        return Intrinsics.areEqual(this.assetType, mAGenieIntroWarningModel.assetType) && Intrinsics.areEqual(this.textWithAccessibility, mAGenieIntroWarningModel.textWithAccessibility);
    }

    @NotNull
    public final MAAssetType getAssetType() {
        return this.assetType;
    }

    @NotNull
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public int hashCode() {
        return (this.assetType.hashCode() * 31) + this.textWithAccessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroWarningModel(assetType=" + this.assetType + ", textWithAccessibility=" + this.textWithAccessibility + ")";
    }
}

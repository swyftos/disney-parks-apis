package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDecorationModel;", "", "selectedItem", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnnotatedPrivateKey.LABEL, "", "trailingIconAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getSelectedItem", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLabel", "()Ljava/lang/String;", "getTrailingIconAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class MAGenieIntroDecorationModel {

    @NotNull
    private final String label;

    @Nullable
    private final TextWithAccessibility selectedItem;

    @NotNull
    private final MAAssetType trailingIconAsset;

    public MAGenieIntroDecorationModel(@Nullable TextWithAccessibility textWithAccessibility, @NotNull String str, @NotNull MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(str, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(mAAssetType, "trailingIconAsset");
        this.selectedItem = textWithAccessibility;
        this.label = str;
        this.trailingIconAsset = mAAssetType;
    }

    public static /* synthetic */ MAGenieIntroDecorationModel copy$default(MAGenieIntroDecorationModel mAGenieIntroDecorationModel, TextWithAccessibility textWithAccessibility, String str, MAAssetType mAAssetType, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAGenieIntroDecorationModel.selectedItem;
        }
        if ((i & 2) != 0) {
            str = mAGenieIntroDecorationModel.label;
        }
        if ((i & 4) != 0) {
            mAAssetType = mAGenieIntroDecorationModel.trailingIconAsset;
        }
        return mAGenieIntroDecorationModel.copy(textWithAccessibility, str, mAAssetType);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getSelectedItem() {
        return this.selectedItem;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getTrailingIconAsset() {
        return this.trailingIconAsset;
    }

    @NotNull
    public final MAGenieIntroDecorationModel copy(@Nullable TextWithAccessibility selectedItem, @NotNull String label, @NotNull MAAssetType trailingIconAsset) {
        Intrinsics.checkNotNullParameter(label, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(trailingIconAsset, "trailingIconAsset");
        return new MAGenieIntroDecorationModel(selectedItem, label, trailingIconAsset);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroDecorationModel)) {
            return false;
        }
        MAGenieIntroDecorationModel mAGenieIntroDecorationModel = (MAGenieIntroDecorationModel) other;
        return Intrinsics.areEqual(this.selectedItem, mAGenieIntroDecorationModel.selectedItem) && Intrinsics.areEqual(this.label, mAGenieIntroDecorationModel.label) && Intrinsics.areEqual(this.trailingIconAsset, mAGenieIntroDecorationModel.trailingIconAsset);
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @Nullable
    public final TextWithAccessibility getSelectedItem() {
        return this.selectedItem;
    }

    @NotNull
    public final MAAssetType getTrailingIconAsset() {
        return this.trailingIconAsset;
    }

    public int hashCode() {
        TextWithAccessibility textWithAccessibility = this.selectedItem;
        return ((((textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31) + this.label.hashCode()) * 31) + this.trailingIconAsset.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroDecorationModel(selectedItem=" + this.selectedItem + ", label=" + this.label + ", trailingIconAsset=" + this.trailingIconAsset + ")";
    }
}

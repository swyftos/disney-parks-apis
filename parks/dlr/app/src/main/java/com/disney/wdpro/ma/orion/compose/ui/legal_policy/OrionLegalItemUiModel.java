package com.disney.wdpro.ma.orion.compose.ui.legal_policy;

import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalItemUiModel;", "", "header", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "productName", "paragraph", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;)V", "getHeader", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getProductName", "getParagraph", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLegalItemUiModel {
    public static final int $stable = MATextStyleConfig.$stable;

    @Nullable
    private final MATextStyleConfig header;

    @Nullable
    private final MATextStyleConfig paragraph;

    @Nullable
    private final MATextStyleConfig productName;

    public OrionLegalItemUiModel(@Nullable MATextStyleConfig mATextStyleConfig, @Nullable MATextStyleConfig mATextStyleConfig2, @Nullable MATextStyleConfig mATextStyleConfig3) {
        this.header = mATextStyleConfig;
        this.productName = mATextStyleConfig2;
        this.paragraph = mATextStyleConfig3;
    }

    public static /* synthetic */ OrionLegalItemUiModel copy$default(OrionLegalItemUiModel orionLegalItemUiModel, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MATextStyleConfig mATextStyleConfig3, int i, Object obj) {
        if ((i & 1) != 0) {
            mATextStyleConfig = orionLegalItemUiModel.header;
        }
        if ((i & 2) != 0) {
            mATextStyleConfig2 = orionLegalItemUiModel.productName;
        }
        if ((i & 4) != 0) {
            mATextStyleConfig3 = orionLegalItemUiModel.paragraph;
        }
        return orionLegalItemUiModel.copy(mATextStyleConfig, mATextStyleConfig2, mATextStyleConfig3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MATextStyleConfig getHeader() {
        return this.header;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MATextStyleConfig getProductName() {
        return this.productName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MATextStyleConfig getParagraph() {
        return this.paragraph;
    }

    @NotNull
    public final OrionLegalItemUiModel copy(@Nullable MATextStyleConfig header, @Nullable MATextStyleConfig productName, @Nullable MATextStyleConfig paragraph) {
        return new OrionLegalItemUiModel(header, productName, paragraph);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLegalItemUiModel)) {
            return false;
        }
        OrionLegalItemUiModel orionLegalItemUiModel = (OrionLegalItemUiModel) other;
        return Intrinsics.areEqual(this.header, orionLegalItemUiModel.header) && Intrinsics.areEqual(this.productName, orionLegalItemUiModel.productName) && Intrinsics.areEqual(this.paragraph, orionLegalItemUiModel.paragraph);
    }

    @Nullable
    public final MATextStyleConfig getHeader() {
        return this.header;
    }

    @Nullable
    public final MATextStyleConfig getParagraph() {
        return this.paragraph;
    }

    @Nullable
    public final MATextStyleConfig getProductName() {
        return this.productName;
    }

    public int hashCode() {
        MATextStyleConfig mATextStyleConfig = this.header;
        int iHashCode = (mATextStyleConfig == null ? 0 : mATextStyleConfig.hashCode()) * 31;
        MATextStyleConfig mATextStyleConfig2 = this.productName;
        int iHashCode2 = (iHashCode + (mATextStyleConfig2 == null ? 0 : mATextStyleConfig2.hashCode())) * 31;
        MATextStyleConfig mATextStyleConfig3 = this.paragraph;
        return iHashCode2 + (mATextStyleConfig3 != null ? mATextStyleConfig3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionLegalItemUiModel(header=" + this.header + ", productName=" + this.productName + ", paragraph=" + this.paragraph + ")";
    }
}

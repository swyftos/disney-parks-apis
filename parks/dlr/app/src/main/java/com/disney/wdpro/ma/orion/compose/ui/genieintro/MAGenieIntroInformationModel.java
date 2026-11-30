package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;", "", "topParagraph", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;", "bottomParagraph", "bulletList", "", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroAssetAndParagraph;", "isMultiProducts", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;Ljava/util/List;Z)V", "getTopParagraph", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;", "getBottomParagraph", "getBulletList", "()Ljava/util/List;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroInformationModel {
    public static final int $stable = 8;

    @NotNull
    private final MAGenieIntroParagraph bottomParagraph;

    @NotNull
    private final List<MAGenieIntroAssetAndParagraph> bulletList;
    private final boolean isMultiProducts;

    @NotNull
    private final MAGenieIntroParagraph topParagraph;

    public MAGenieIntroInformationModel(@NotNull MAGenieIntroParagraph mAGenieIntroParagraph, @NotNull MAGenieIntroParagraph mAGenieIntroParagraph2, @NotNull List<MAGenieIntroAssetAndParagraph> list, boolean z) {
        Intrinsics.checkNotNullParameter(mAGenieIntroParagraph, "topParagraph");
        Intrinsics.checkNotNullParameter(mAGenieIntroParagraph2, "bottomParagraph");
        Intrinsics.checkNotNullParameter(list, "bulletList");
        this.topParagraph = mAGenieIntroParagraph;
        this.bottomParagraph = mAGenieIntroParagraph2;
        this.bulletList = list;
        this.isMultiProducts = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAGenieIntroInformationModel copy$default(MAGenieIntroInformationModel mAGenieIntroInformationModel, MAGenieIntroParagraph mAGenieIntroParagraph, MAGenieIntroParagraph mAGenieIntroParagraph2, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            mAGenieIntroParagraph = mAGenieIntroInformationModel.topParagraph;
        }
        if ((i & 2) != 0) {
            mAGenieIntroParagraph2 = mAGenieIntroInformationModel.bottomParagraph;
        }
        if ((i & 4) != 0) {
            list = mAGenieIntroInformationModel.bulletList;
        }
        if ((i & 8) != 0) {
            z = mAGenieIntroInformationModel.isMultiProducts;
        }
        return mAGenieIntroInformationModel.copy(mAGenieIntroParagraph, mAGenieIntroParagraph2, list, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAGenieIntroParagraph getTopParagraph() {
        return this.topParagraph;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAGenieIntroParagraph getBottomParagraph() {
        return this.bottomParagraph;
    }

    @NotNull
    public final List<MAGenieIntroAssetAndParagraph> component3() {
        return this.bulletList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsMultiProducts() {
        return this.isMultiProducts;
    }

    @NotNull
    public final MAGenieIntroInformationModel copy(@NotNull MAGenieIntroParagraph topParagraph, @NotNull MAGenieIntroParagraph bottomParagraph, @NotNull List<MAGenieIntroAssetAndParagraph> bulletList, boolean isMultiProducts) {
        Intrinsics.checkNotNullParameter(topParagraph, "topParagraph");
        Intrinsics.checkNotNullParameter(bottomParagraph, "bottomParagraph");
        Intrinsics.checkNotNullParameter(bulletList, "bulletList");
        return new MAGenieIntroInformationModel(topParagraph, bottomParagraph, bulletList, isMultiProducts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroInformationModel)) {
            return false;
        }
        MAGenieIntroInformationModel mAGenieIntroInformationModel = (MAGenieIntroInformationModel) other;
        return Intrinsics.areEqual(this.topParagraph, mAGenieIntroInformationModel.topParagraph) && Intrinsics.areEqual(this.bottomParagraph, mAGenieIntroInformationModel.bottomParagraph) && Intrinsics.areEqual(this.bulletList, mAGenieIntroInformationModel.bulletList) && this.isMultiProducts == mAGenieIntroInformationModel.isMultiProducts;
    }

    @NotNull
    public final MAGenieIntroParagraph getBottomParagraph() {
        return this.bottomParagraph;
    }

    @NotNull
    public final List<MAGenieIntroAssetAndParagraph> getBulletList() {
        return this.bulletList;
    }

    @NotNull
    public final MAGenieIntroParagraph getTopParagraph() {
        return this.topParagraph;
    }

    public int hashCode() {
        return (((((this.topParagraph.hashCode() * 31) + this.bottomParagraph.hashCode()) * 31) + this.bulletList.hashCode()) * 31) + Boolean.hashCode(this.isMultiProducts);
    }

    public final boolean isMultiProducts() {
        return this.isMultiProducts;
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroInformationModel(topParagraph=" + this.topParagraph + ", bottomParagraph=" + this.bottomParagraph + ", bulletList=" + this.bulletList + ", isMultiProducts=" + this.isMultiProducts + ")";
    }
}

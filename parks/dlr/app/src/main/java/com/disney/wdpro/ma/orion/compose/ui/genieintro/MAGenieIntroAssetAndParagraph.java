package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroAssetAndParagraph;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "paragraph", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getParagraph", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroParagraph;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroAssetAndParagraph {
    public static final int $stable = 8;

    @Nullable
    private final MAAssetType asset;

    @NotNull
    private final MAGenieIntroParagraph paragraph;

    public MAGenieIntroAssetAndParagraph(@Nullable MAAssetType mAAssetType, @NotNull MAGenieIntroParagraph mAGenieIntroParagraph) {
        Intrinsics.checkNotNullParameter(mAGenieIntroParagraph, "paragraph");
        this.asset = mAAssetType;
        this.paragraph = mAGenieIntroParagraph;
    }

    public static /* synthetic */ MAGenieIntroAssetAndParagraph copy$default(MAGenieIntroAssetAndParagraph mAGenieIntroAssetAndParagraph, MAAssetType mAAssetType, MAGenieIntroParagraph mAGenieIntroParagraph, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAGenieIntroAssetAndParagraph.asset;
        }
        if ((i & 2) != 0) {
            mAGenieIntroParagraph = mAGenieIntroAssetAndParagraph.paragraph;
        }
        return mAGenieIntroAssetAndParagraph.copy(mAAssetType, mAGenieIntroParagraph);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAGenieIntroParagraph getParagraph() {
        return this.paragraph;
    }

    @NotNull
    public final MAGenieIntroAssetAndParagraph copy(@Nullable MAAssetType asset, @NotNull MAGenieIntroParagraph paragraph) {
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        return new MAGenieIntroAssetAndParagraph(asset, paragraph);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroAssetAndParagraph)) {
            return false;
        }
        MAGenieIntroAssetAndParagraph mAGenieIntroAssetAndParagraph = (MAGenieIntroAssetAndParagraph) other;
        return Intrinsics.areEqual(this.asset, mAGenieIntroAssetAndParagraph.asset) && Intrinsics.areEqual(this.paragraph, mAGenieIntroAssetAndParagraph.paragraph);
    }

    @Nullable
    public final MAAssetType getAsset() {
        return this.asset;
    }

    @NotNull
    public final MAGenieIntroParagraph getParagraph() {
        return this.paragraph;
    }

    public int hashCode() {
        MAAssetType mAAssetType = this.asset;
        return ((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.paragraph.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroAssetAndParagraph(asset=" + this.asset + ", paragraph=" + this.paragraph + ")";
    }
}

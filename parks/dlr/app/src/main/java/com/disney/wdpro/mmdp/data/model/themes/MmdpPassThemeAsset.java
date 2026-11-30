package com.disney.wdpro.mmdp.data.model.themes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.common.MmdpImageHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeAsset;", "", "imageHolder", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;", "color", "", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;I)V", "getImageHolder", "()Lcom/disney/wdpro/mmdp/data/model/common/MmdpImageHolder;", "getColor", "()I", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "toString", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpPassThemeAsset {
    private final int color;

    @NotNull
    private final MmdpImageHolder imageHolder;

    public MmdpPassThemeAsset(@NotNull MmdpImageHolder mmdpImageHolder, int i) {
        Intrinsics.checkNotNullParameter(mmdpImageHolder, "imageHolder");
        this.imageHolder = mmdpImageHolder;
        this.color = i;
    }

    public static /* synthetic */ MmdpPassThemeAsset copy$default(MmdpPassThemeAsset mmdpPassThemeAsset, MmdpImageHolder mmdpImageHolder, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mmdpImageHolder = mmdpPassThemeAsset.imageHolder;
        }
        if ((i2 & 2) != 0) {
            i = mmdpPassThemeAsset.color;
        }
        return mmdpPassThemeAsset.copy(mmdpImageHolder, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpImageHolder getImageHolder() {
        return this.imageHolder;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    @NotNull
    public final MmdpPassThemeAsset copy(@NotNull MmdpImageHolder imageHolder, int color) {
        Intrinsics.checkNotNullParameter(imageHolder, "imageHolder");
        return new MmdpPassThemeAsset(imageHolder, color);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpPassThemeAsset)) {
            return false;
        }
        MmdpPassThemeAsset mmdpPassThemeAsset = (MmdpPassThemeAsset) other;
        return Intrinsics.areEqual(this.imageHolder, mmdpPassThemeAsset.imageHolder) && this.color == mmdpPassThemeAsset.color;
    }

    public final int getColor() {
        return this.color;
    }

    @NotNull
    public final MmdpImageHolder getImageHolder() {
        return this.imageHolder;
    }

    public int hashCode() {
        return (this.imageHolder.hashCode() * 31) + Integer.hashCode(this.color);
    }

    @NotNull
    public String toString() {
        return "MmdpPassThemeAsset(imageHolder=" + this.imageHolder + ", color=" + this.color + ")";
    }
}

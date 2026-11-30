package com.disney.wdpro.ma.support.jam;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamSectionResolutionsViewBuilderConfig;", "", "bottomMargin", "", "topMargin", "<init>", "(II)V", "getBottomMargin", "()I", "getTopMargin", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAJamSectionResolutionsViewBuilderConfig {
    private final int bottomMargin;
    private final int topMargin;

    public MAJamSectionResolutionsViewBuilderConfig(int i, int i2) {
        this.bottomMargin = i;
        this.topMargin = i2;
    }

    public static /* synthetic */ MAJamSectionResolutionsViewBuilderConfig copy$default(MAJamSectionResolutionsViewBuilderConfig mAJamSectionResolutionsViewBuilderConfig, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = mAJamSectionResolutionsViewBuilderConfig.bottomMargin;
        }
        if ((i3 & 2) != 0) {
            i2 = mAJamSectionResolutionsViewBuilderConfig.topMargin;
        }
        return mAJamSectionResolutionsViewBuilderConfig.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTopMargin() {
        return this.topMargin;
    }

    @NotNull
    public final MAJamSectionResolutionsViewBuilderConfig copy(int bottomMargin, int topMargin) {
        return new MAJamSectionResolutionsViewBuilderConfig(bottomMargin, topMargin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAJamSectionResolutionsViewBuilderConfig)) {
            return false;
        }
        MAJamSectionResolutionsViewBuilderConfig mAJamSectionResolutionsViewBuilderConfig = (MAJamSectionResolutionsViewBuilderConfig) other;
        return this.bottomMargin == mAJamSectionResolutionsViewBuilderConfig.bottomMargin && this.topMargin == mAJamSectionResolutionsViewBuilderConfig.topMargin;
    }

    public final int getBottomMargin() {
        return this.bottomMargin;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public int hashCode() {
        return (Integer.hashCode(this.bottomMargin) * 31) + Integer.hashCode(this.topMargin);
    }

    @NotNull
    public String toString() {
        return "MAJamSectionResolutionsViewBuilderConfig(bottomMargin=" + this.bottomMargin + ", topMargin=" + this.topMargin + ")";
    }
}

package com.disney.wdpro.mmdp.data.model.themes;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0019¨\u0006&"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "", "themeId", "", "assetId", "name", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "rank", "", "themeAsset", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeAsset;", "isVisible", "", "isActive", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;ILcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeAsset;ZZ)V", "getThemeId", "()Ljava/lang/String;", "getAssetId", "getName", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getRank", "()I", "getThemeAsset", "()Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassThemeAsset;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "other", "hashCode", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpPassTheme {

    @NotNull
    private final String assetId;
    private final boolean isActive;
    private final boolean isVisible;

    @NotNull
    private final MmdpAccessibilityText name;
    private final int rank;

    @NotNull
    private final MmdpPassThemeAsset themeAsset;

    @NotNull
    private final String themeId;

    public MmdpPassTheme(@NotNull String str, @NotNull String str2, @NotNull MmdpAccessibilityText mmdpAccessibilityText, int i, @NotNull MmdpPassThemeAsset mmdpPassThemeAsset, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "themeId");
        Intrinsics.checkNotNullParameter(str2, "assetId");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "name");
        Intrinsics.checkNotNullParameter(mmdpPassThemeAsset, "themeAsset");
        this.themeId = str;
        this.assetId = str2;
        this.name = mmdpAccessibilityText;
        this.rank = i;
        this.themeAsset = mmdpPassThemeAsset;
        this.isVisible = z;
        this.isActive = z2;
    }

    public static /* synthetic */ MmdpPassTheme copy$default(MmdpPassTheme mmdpPassTheme, String str, String str2, MmdpAccessibilityText mmdpAccessibilityText, int i, MmdpPassThemeAsset mmdpPassThemeAsset, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mmdpPassTheme.themeId;
        }
        if ((i2 & 2) != 0) {
            str2 = mmdpPassTheme.assetId;
        }
        if ((i2 & 4) != 0) {
            mmdpAccessibilityText = mmdpPassTheme.name;
        }
        if ((i2 & 8) != 0) {
            i = mmdpPassTheme.rank;
        }
        if ((i2 & 16) != 0) {
            mmdpPassThemeAsset = mmdpPassTheme.themeAsset;
        }
        if ((i2 & 32) != 0) {
            z = mmdpPassTheme.isVisible;
        }
        if ((i2 & 64) != 0) {
            z2 = mmdpPassTheme.isActive;
        }
        boolean z3 = z;
        boolean z4 = z2;
        MmdpPassThemeAsset mmdpPassThemeAsset2 = mmdpPassThemeAsset;
        MmdpAccessibilityText mmdpAccessibilityText2 = mmdpAccessibilityText;
        return mmdpPassTheme.copy(str, str2, mmdpAccessibilityText2, i, mmdpPassThemeAsset2, z3, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getThemeId() {
        return this.themeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAccessibilityText getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRank() {
        return this.rank;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MmdpPassThemeAsset getThemeAsset() {
        return this.themeAsset;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    @NotNull
    public final MmdpPassTheme copy(@NotNull String themeId, @NotNull String assetId, @NotNull MmdpAccessibilityText name, int rank, @NotNull MmdpPassThemeAsset themeAsset, boolean isVisible, boolean isActive) {
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(themeAsset, "themeAsset");
        return new MmdpPassTheme(themeId, assetId, name, rank, themeAsset, isVisible, isActive);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpPassTheme)) {
            return false;
        }
        MmdpPassTheme mmdpPassTheme = (MmdpPassTheme) other;
        return Intrinsics.areEqual(this.themeId, mmdpPassTheme.themeId) && Intrinsics.areEqual(this.assetId, mmdpPassTheme.assetId) && Intrinsics.areEqual(this.name, mmdpPassTheme.name) && this.rank == mmdpPassTheme.rank && Intrinsics.areEqual(this.themeAsset, mmdpPassTheme.themeAsset) && this.isVisible == mmdpPassTheme.isVisible && this.isActive == mmdpPassTheme.isActive;
    }

    @NotNull
    public final String getAssetId() {
        return this.assetId;
    }

    @NotNull
    public final MmdpAccessibilityText getName() {
        return this.name;
    }

    public final int getRank() {
        return this.rank;
    }

    @NotNull
    public final MmdpPassThemeAsset getThemeAsset() {
        return this.themeAsset;
    }

    @NotNull
    public final String getThemeId() {
        return this.themeId;
    }

    public int hashCode() {
        return (((((((((((this.themeId.hashCode() * 31) + this.assetId.hashCode()) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.rank)) * 31) + this.themeAsset.hashCode()) * 31) + Boolean.hashCode(this.isVisible)) * 31) + Boolean.hashCode(this.isActive);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    @NotNull
    public String toString() {
        return "MmdpPassTheme(themeId=" + this.themeId + ", assetId=" + this.assetId + ", name=" + this.name + ", rank=" + this.rank + ", themeAsset=" + this.themeAsset + ", isVisible=" + this.isVisible + ", isActive=" + this.isActive + ")";
    }
}

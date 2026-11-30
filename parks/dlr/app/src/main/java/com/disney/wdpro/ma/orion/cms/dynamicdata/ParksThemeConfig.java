package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.assets.adapter.background.MABackgroundDocument;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ParksThemeConfig;", "", "parkSectionHeaderBackground", "Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundDocument;", "sectionHeaderBackgroundColor", "", "tabTextColor", "<init>", "(Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundDocument;Ljava/lang/String;Ljava/lang/String;)V", "getParkSectionHeaderBackground", "()Lcom/disney/wdpro/ma/assets/adapter/background/MABackgroundDocument;", "getSectionHeaderBackgroundColor", "()Ljava/lang/String;", "getTabTextColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ParksThemeConfig {

    @Nullable
    private final MABackgroundDocument parkSectionHeaderBackground;

    @Nullable
    private final String sectionHeaderBackgroundColor;

    @Nullable
    private final String tabTextColor;

    public ParksThemeConfig(@Nullable MABackgroundDocument mABackgroundDocument, @Nullable String str, @Nullable String str2) {
        this.parkSectionHeaderBackground = mABackgroundDocument;
        this.sectionHeaderBackgroundColor = str;
        this.tabTextColor = str2;
    }

    public static /* synthetic */ ParksThemeConfig copy$default(ParksThemeConfig parksThemeConfig, MABackgroundDocument mABackgroundDocument, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            mABackgroundDocument = parksThemeConfig.parkSectionHeaderBackground;
        }
        if ((i & 2) != 0) {
            str = parksThemeConfig.sectionHeaderBackgroundColor;
        }
        if ((i & 4) != 0) {
            str2 = parksThemeConfig.tabTextColor;
        }
        return parksThemeConfig.copy(mABackgroundDocument, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MABackgroundDocument getParkSectionHeaderBackground() {
        return this.parkSectionHeaderBackground;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSectionHeaderBackgroundColor() {
        return this.sectionHeaderBackgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTabTextColor() {
        return this.tabTextColor;
    }

    @NotNull
    public final ParksThemeConfig copy(@Nullable MABackgroundDocument parkSectionHeaderBackground, @Nullable String sectionHeaderBackgroundColor, @Nullable String tabTextColor) {
        return new ParksThemeConfig(parkSectionHeaderBackground, sectionHeaderBackgroundColor, tabTextColor);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParksThemeConfig)) {
            return false;
        }
        ParksThemeConfig parksThemeConfig = (ParksThemeConfig) other;
        return Intrinsics.areEqual(this.parkSectionHeaderBackground, parksThemeConfig.parkSectionHeaderBackground) && Intrinsics.areEqual(this.sectionHeaderBackgroundColor, parksThemeConfig.sectionHeaderBackgroundColor) && Intrinsics.areEqual(this.tabTextColor, parksThemeConfig.tabTextColor);
    }

    @Nullable
    public final MABackgroundDocument getParkSectionHeaderBackground() {
        return this.parkSectionHeaderBackground;
    }

    @Nullable
    public final String getSectionHeaderBackgroundColor() {
        return this.sectionHeaderBackgroundColor;
    }

    @Nullable
    public final String getTabTextColor() {
        return this.tabTextColor;
    }

    public int hashCode() {
        MABackgroundDocument mABackgroundDocument = this.parkSectionHeaderBackground;
        int iHashCode = (mABackgroundDocument == null ? 0 : mABackgroundDocument.hashCode()) * 31;
        String str = this.sectionHeaderBackgroundColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tabTextColor;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParksThemeConfig(parkSectionHeaderBackground=" + this.parkSectionHeaderBackground + ", sectionHeaderBackgroundColor=" + this.sectionHeaderBackgroundColor + ", tabTextColor=" + this.tabTextColor + ")";
    }
}

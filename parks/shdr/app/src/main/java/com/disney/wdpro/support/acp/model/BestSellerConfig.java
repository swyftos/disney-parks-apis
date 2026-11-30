package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J]\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/acp/model/BestSellerConfig;", "Ljava/io/Serializable;", "bestSellerTopBannerUrlForAndroid", "", "bestSellerTopBannerUrlForiOS", "bestSellerFirstBackgroundColor", "bestSellerSecondBackgroundColor", "bestSellerPageTitle", "tabBackgroundColor", "Lcom/disney/wdpro/support/acp/model/ColorStateList;", "tabTextColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/ColorStateList;Lcom/disney/wdpro/support/acp/model/ColorStateList;)V", "getBestSellerTopBannerUrlForAndroid", "()Ljava/lang/String;", "getBestSellerTopBannerUrlForiOS", "getBestSellerFirstBackgroundColor", "getBestSellerSecondBackgroundColor", "getBestSellerPageTitle", "getTabBackgroundColor", "()Lcom/disney/wdpro/support/acp/model/ColorStateList;", "getTabTextColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BestSellerConfig implements Serializable {
    private final String bestSellerFirstBackgroundColor;
    private final String bestSellerPageTitle;
    private final String bestSellerSecondBackgroundColor;
    private final String bestSellerTopBannerUrlForAndroid;
    private final String bestSellerTopBannerUrlForiOS;
    private final ColorStateList tabBackgroundColor;
    private final ColorStateList tabTextColor;

    public BestSellerConfig(String str, String str2, String str3, String str4, String str5, ColorStateList colorStateList, ColorStateList colorStateList2) {
        this.bestSellerTopBannerUrlForAndroid = str;
        this.bestSellerTopBannerUrlForiOS = str2;
        this.bestSellerFirstBackgroundColor = str3;
        this.bestSellerSecondBackgroundColor = str4;
        this.bestSellerPageTitle = str5;
        this.tabBackgroundColor = colorStateList;
        this.tabTextColor = colorStateList2;
    }

    public static /* synthetic */ BestSellerConfig copy$default(BestSellerConfig bestSellerConfig, String str, String str2, String str3, String str4, String str5, ColorStateList colorStateList, ColorStateList colorStateList2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bestSellerConfig.bestSellerTopBannerUrlForAndroid;
        }
        if ((i & 2) != 0) {
            str2 = bestSellerConfig.bestSellerTopBannerUrlForiOS;
        }
        if ((i & 4) != 0) {
            str3 = bestSellerConfig.bestSellerFirstBackgroundColor;
        }
        if ((i & 8) != 0) {
            str4 = bestSellerConfig.bestSellerSecondBackgroundColor;
        }
        if ((i & 16) != 0) {
            str5 = bestSellerConfig.bestSellerPageTitle;
        }
        if ((i & 32) != 0) {
            colorStateList = bestSellerConfig.tabBackgroundColor;
        }
        if ((i & 64) != 0) {
            colorStateList2 = bestSellerConfig.tabTextColor;
        }
        ColorStateList colorStateList3 = colorStateList;
        ColorStateList colorStateList4 = colorStateList2;
        String str6 = str5;
        String str7 = str3;
        return bestSellerConfig.copy(str, str2, str7, str4, str6, colorStateList3, colorStateList4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBestSellerTopBannerUrlForAndroid() {
        return this.bestSellerTopBannerUrlForAndroid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBestSellerTopBannerUrlForiOS() {
        return this.bestSellerTopBannerUrlForiOS;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBestSellerFirstBackgroundColor() {
        return this.bestSellerFirstBackgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBestSellerSecondBackgroundColor() {
        return this.bestSellerSecondBackgroundColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBestSellerPageTitle() {
        return this.bestSellerPageTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ColorStateList getTabBackgroundColor() {
        return this.tabBackgroundColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ColorStateList getTabTextColor() {
        return this.tabTextColor;
    }

    public final BestSellerConfig copy(String bestSellerTopBannerUrlForAndroid, String bestSellerTopBannerUrlForiOS, String bestSellerFirstBackgroundColor, String bestSellerSecondBackgroundColor, String bestSellerPageTitle, ColorStateList tabBackgroundColor, ColorStateList tabTextColor) {
        return new BestSellerConfig(bestSellerTopBannerUrlForAndroid, bestSellerTopBannerUrlForiOS, bestSellerFirstBackgroundColor, bestSellerSecondBackgroundColor, bestSellerPageTitle, tabBackgroundColor, tabTextColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BestSellerConfig)) {
            return false;
        }
        BestSellerConfig bestSellerConfig = (BestSellerConfig) other;
        return Intrinsics.areEqual(this.bestSellerTopBannerUrlForAndroid, bestSellerConfig.bestSellerTopBannerUrlForAndroid) && Intrinsics.areEqual(this.bestSellerTopBannerUrlForiOS, bestSellerConfig.bestSellerTopBannerUrlForiOS) && Intrinsics.areEqual(this.bestSellerFirstBackgroundColor, bestSellerConfig.bestSellerFirstBackgroundColor) && Intrinsics.areEqual(this.bestSellerSecondBackgroundColor, bestSellerConfig.bestSellerSecondBackgroundColor) && Intrinsics.areEqual(this.bestSellerPageTitle, bestSellerConfig.bestSellerPageTitle) && Intrinsics.areEqual(this.tabBackgroundColor, bestSellerConfig.tabBackgroundColor) && Intrinsics.areEqual(this.tabTextColor, bestSellerConfig.tabTextColor);
    }

    public final String getBestSellerFirstBackgroundColor() {
        return this.bestSellerFirstBackgroundColor;
    }

    public final String getBestSellerPageTitle() {
        return this.bestSellerPageTitle;
    }

    public final String getBestSellerSecondBackgroundColor() {
        return this.bestSellerSecondBackgroundColor;
    }

    public final String getBestSellerTopBannerUrlForAndroid() {
        return this.bestSellerTopBannerUrlForAndroid;
    }

    public final String getBestSellerTopBannerUrlForiOS() {
        return this.bestSellerTopBannerUrlForiOS;
    }

    public final ColorStateList getTabBackgroundColor() {
        return this.tabBackgroundColor;
    }

    public final ColorStateList getTabTextColor() {
        return this.tabTextColor;
    }

    public int hashCode() {
        String str = this.bestSellerTopBannerUrlForAndroid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bestSellerTopBannerUrlForiOS;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bestSellerFirstBackgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bestSellerSecondBackgroundColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bestSellerPageTitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ColorStateList colorStateList = this.tabBackgroundColor;
        int iHashCode6 = (iHashCode5 + (colorStateList == null ? 0 : colorStateList.hashCode())) * 31;
        ColorStateList colorStateList2 = this.tabTextColor;
        return iHashCode6 + (colorStateList2 != null ? colorStateList2.hashCode() : 0);
    }

    public String toString() {
        return "BestSellerConfig(bestSellerTopBannerUrlForAndroid=" + this.bestSellerTopBannerUrlForAndroid + ", bestSellerTopBannerUrlForiOS=" + this.bestSellerTopBannerUrlForiOS + ", bestSellerFirstBackgroundColor=" + this.bestSellerFirstBackgroundColor + ", bestSellerSecondBackgroundColor=" + this.bestSellerSecondBackgroundColor + ", bestSellerPageTitle=" + this.bestSellerPageTitle + ", tabBackgroundColor=" + this.tabBackgroundColor + ", tabTextColor=" + this.tabTextColor + ")";
    }
}

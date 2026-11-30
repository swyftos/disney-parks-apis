package com.disney.wdpro.support.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/models/PromotionCard;", "", "backGroundColor", "", "sketchViewUrl", "promotionTitle", "promotionDes", "promotionLinkText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackGroundColor", "()Ljava/lang/String;", "setBackGroundColor", "(Ljava/lang/String;)V", "getSketchViewUrl", "setSketchViewUrl", "getPromotionTitle", "setPromotionTitle", "getPromotionDes", "setPromotionDes", "getPromotionLinkText", "setPromotionLinkText", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PromotionCard {
    private String backGroundColor;
    private String promotionDes;
    private String promotionLinkText;
    private String promotionTitle;
    private String sketchViewUrl;

    public PromotionCard(String backGroundColor, String sketchViewUrl, String promotionTitle, String promotionDes, String promotionLinkText) {
        Intrinsics.checkNotNullParameter(backGroundColor, "backGroundColor");
        Intrinsics.checkNotNullParameter(sketchViewUrl, "sketchViewUrl");
        Intrinsics.checkNotNullParameter(promotionTitle, "promotionTitle");
        Intrinsics.checkNotNullParameter(promotionDes, "promotionDes");
        Intrinsics.checkNotNullParameter(promotionLinkText, "promotionLinkText");
        this.backGroundColor = backGroundColor;
        this.sketchViewUrl = sketchViewUrl;
        this.promotionTitle = promotionTitle;
        this.promotionDes = promotionDes;
        this.promotionLinkText = promotionLinkText;
    }

    public static /* synthetic */ PromotionCard copy$default(PromotionCard promotionCard, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = promotionCard.backGroundColor;
        }
        if ((i & 2) != 0) {
            str2 = promotionCard.sketchViewUrl;
        }
        if ((i & 4) != 0) {
            str3 = promotionCard.promotionTitle;
        }
        if ((i & 8) != 0) {
            str4 = promotionCard.promotionDes;
        }
        if ((i & 16) != 0) {
            str5 = promotionCard.promotionLinkText;
        }
        String str6 = str5;
        String str7 = str3;
        return promotionCard.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBackGroundColor() {
        return this.backGroundColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSketchViewUrl() {
        return this.sketchViewUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPromotionTitle() {
        return this.promotionTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPromotionDes() {
        return this.promotionDes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPromotionLinkText() {
        return this.promotionLinkText;
    }

    public final PromotionCard copy(String backGroundColor, String sketchViewUrl, String promotionTitle, String promotionDes, String promotionLinkText) {
        Intrinsics.checkNotNullParameter(backGroundColor, "backGroundColor");
        Intrinsics.checkNotNullParameter(sketchViewUrl, "sketchViewUrl");
        Intrinsics.checkNotNullParameter(promotionTitle, "promotionTitle");
        Intrinsics.checkNotNullParameter(promotionDes, "promotionDes");
        Intrinsics.checkNotNullParameter(promotionLinkText, "promotionLinkText");
        return new PromotionCard(backGroundColor, sketchViewUrl, promotionTitle, promotionDes, promotionLinkText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromotionCard)) {
            return false;
        }
        PromotionCard promotionCard = (PromotionCard) other;
        return Intrinsics.areEqual(this.backGroundColor, promotionCard.backGroundColor) && Intrinsics.areEqual(this.sketchViewUrl, promotionCard.sketchViewUrl) && Intrinsics.areEqual(this.promotionTitle, promotionCard.promotionTitle) && Intrinsics.areEqual(this.promotionDes, promotionCard.promotionDes) && Intrinsics.areEqual(this.promotionLinkText, promotionCard.promotionLinkText);
    }

    public final String getBackGroundColor() {
        return this.backGroundColor;
    }

    public final String getPromotionDes() {
        return this.promotionDes;
    }

    public final String getPromotionLinkText() {
        return this.promotionLinkText;
    }

    public final String getPromotionTitle() {
        return this.promotionTitle;
    }

    public final String getSketchViewUrl() {
        return this.sketchViewUrl;
    }

    public int hashCode() {
        return (((((((this.backGroundColor.hashCode() * 31) + this.sketchViewUrl.hashCode()) * 31) + this.promotionTitle.hashCode()) * 31) + this.promotionDes.hashCode()) * 31) + this.promotionLinkText.hashCode();
    }

    public final void setBackGroundColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backGroundColor = str;
    }

    public final void setPromotionDes(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.promotionDes = str;
    }

    public final void setPromotionLinkText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.promotionLinkText = str;
    }

    public final void setPromotionTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.promotionTitle = str;
    }

    public final void setSketchViewUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sketchViewUrl = str;
    }

    public String toString() {
        return "PromotionCard(backGroundColor=" + this.backGroundColor + ", sketchViewUrl=" + this.sketchViewUrl + ", promotionTitle=" + this.promotionTitle + ", promotionDes=" + this.promotionDes + ", promotionLinkText=" + this.promotionLinkText + ")";
    }
}

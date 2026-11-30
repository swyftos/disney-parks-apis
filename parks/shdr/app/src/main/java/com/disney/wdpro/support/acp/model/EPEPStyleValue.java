package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/support/acp/model/EPEPStyleValue;", "Ljava/io/Serializable;", "productTypeId", "", "cardColor", "redemptionImageUrl", "Lcom/disney/wdpro/support/acp/model/RedemptionImageURLForEP;", "showParentVID", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/RedemptionImageURLForEP;Z)V", "getProductTypeId", "()Ljava/lang/String;", "getCardColor", "getRedemptionImageUrl", "()Lcom/disney/wdpro/support/acp/model/RedemptionImageURLForEP;", "getShowParentVID", "()Z", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EPEPStyleValue implements Serializable {
    private final String cardColor;
    private final String productTypeId;
    private final RedemptionImageURLForEP redemptionImageUrl;
    private final boolean showParentVID;

    public EPEPStyleValue(String productTypeId, String cardColor, RedemptionImageURLForEP redemptionImageUrl, boolean z) {
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        Intrinsics.checkNotNullParameter(cardColor, "cardColor");
        Intrinsics.checkNotNullParameter(redemptionImageUrl, "redemptionImageUrl");
        this.productTypeId = productTypeId;
        this.cardColor = cardColor;
        this.redemptionImageUrl = redemptionImageUrl;
        this.showParentVID = z;
    }

    public static /* synthetic */ EPEPStyleValue copy$default(EPEPStyleValue ePEPStyleValue, String str, String str2, RedemptionImageURLForEP redemptionImageURLForEP, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ePEPStyleValue.productTypeId;
        }
        if ((i & 2) != 0) {
            str2 = ePEPStyleValue.cardColor;
        }
        if ((i & 4) != 0) {
            redemptionImageURLForEP = ePEPStyleValue.redemptionImageUrl;
        }
        if ((i & 8) != 0) {
            z = ePEPStyleValue.showParentVID;
        }
        return ePEPStyleValue.copy(str, str2, redemptionImageURLForEP, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductTypeId() {
        return this.productTypeId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCardColor() {
        return this.cardColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RedemptionImageURLForEP getRedemptionImageUrl() {
        return this.redemptionImageUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowParentVID() {
        return this.showParentVID;
    }

    public final EPEPStyleValue copy(String productTypeId, String cardColor, RedemptionImageURLForEP redemptionImageUrl, boolean showParentVID) {
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        Intrinsics.checkNotNullParameter(cardColor, "cardColor");
        Intrinsics.checkNotNullParameter(redemptionImageUrl, "redemptionImageUrl");
        return new EPEPStyleValue(productTypeId, cardColor, redemptionImageUrl, showParentVID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EPEPStyleValue)) {
            return false;
        }
        EPEPStyleValue ePEPStyleValue = (EPEPStyleValue) other;
        return Intrinsics.areEqual(this.productTypeId, ePEPStyleValue.productTypeId) && Intrinsics.areEqual(this.cardColor, ePEPStyleValue.cardColor) && Intrinsics.areEqual(this.redemptionImageUrl, ePEPStyleValue.redemptionImageUrl) && this.showParentVID == ePEPStyleValue.showParentVID;
    }

    public final String getCardColor() {
        return this.cardColor;
    }

    public final String getProductTypeId() {
        return this.productTypeId;
    }

    public final RedemptionImageURLForEP getRedemptionImageUrl() {
        return this.redemptionImageUrl;
    }

    public final boolean getShowParentVID() {
        return this.showParentVID;
    }

    public int hashCode() {
        return (((((this.productTypeId.hashCode() * 31) + this.cardColor.hashCode()) * 31) + this.redemptionImageUrl.hashCode()) * 31) + Boolean.hashCode(this.showParentVID);
    }

    public String toString() {
        return "EPEPStyleValue(productTypeId=" + this.productTypeId + ", cardColor=" + this.cardColor + ", redemptionImageUrl=" + this.redemptionImageUrl + ", showParentVID=" + this.showParentVID + ")";
    }
}

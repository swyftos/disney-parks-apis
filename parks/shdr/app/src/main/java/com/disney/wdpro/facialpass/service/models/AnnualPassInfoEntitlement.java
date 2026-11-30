package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/AnnualPassInfoEntitlement;", "", FacialPassConstants.KEY_REQUEST_VISUAL_ID, "", "orderConfirmationNumber", "productTypeId", "alternativeProductTypeId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVisualId", "()Ljava/lang/String;", "getOrderConfirmationNumber", "getProductTypeId", "getAlternativeProductTypeId", "component1", "component2", "component3", "component4", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnnualPassInfoEntitlement {
    private final String alternativeProductTypeId;
    private final String orderConfirmationNumber;
    private final String productTypeId;
    private final String visualId;

    public AnnualPassInfoEntitlement(String visualId, String orderConfirmationNumber, String productTypeId, String str) {
        Intrinsics.checkNotNullParameter(visualId, "visualId");
        Intrinsics.checkNotNullParameter(orderConfirmationNumber, "orderConfirmationNumber");
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        this.visualId = visualId;
        this.orderConfirmationNumber = orderConfirmationNumber;
        this.productTypeId = productTypeId;
        this.alternativeProductTypeId = str;
    }

    public static /* synthetic */ AnnualPassInfoEntitlement copy$default(AnnualPassInfoEntitlement annualPassInfoEntitlement, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = annualPassInfoEntitlement.visualId;
        }
        if ((i & 2) != 0) {
            str2 = annualPassInfoEntitlement.orderConfirmationNumber;
        }
        if ((i & 4) != 0) {
            str3 = annualPassInfoEntitlement.productTypeId;
        }
        if ((i & 8) != 0) {
            str4 = annualPassInfoEntitlement.alternativeProductTypeId;
        }
        return annualPassInfoEntitlement.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVisualId() {
        return this.visualId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOrderConfirmationNumber() {
        return this.orderConfirmationNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductTypeId() {
        return this.productTypeId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAlternativeProductTypeId() {
        return this.alternativeProductTypeId;
    }

    public final AnnualPassInfoEntitlement copy(String visualId, String orderConfirmationNumber, String productTypeId, String alternativeProductTypeId) {
        Intrinsics.checkNotNullParameter(visualId, "visualId");
        Intrinsics.checkNotNullParameter(orderConfirmationNumber, "orderConfirmationNumber");
        Intrinsics.checkNotNullParameter(productTypeId, "productTypeId");
        return new AnnualPassInfoEntitlement(visualId, orderConfirmationNumber, productTypeId, alternativeProductTypeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnualPassInfoEntitlement)) {
            return false;
        }
        AnnualPassInfoEntitlement annualPassInfoEntitlement = (AnnualPassInfoEntitlement) other;
        return Intrinsics.areEqual(this.visualId, annualPassInfoEntitlement.visualId) && Intrinsics.areEqual(this.orderConfirmationNumber, annualPassInfoEntitlement.orderConfirmationNumber) && Intrinsics.areEqual(this.productTypeId, annualPassInfoEntitlement.productTypeId) && Intrinsics.areEqual(this.alternativeProductTypeId, annualPassInfoEntitlement.alternativeProductTypeId);
    }

    public final String getAlternativeProductTypeId() {
        return this.alternativeProductTypeId;
    }

    public final String getOrderConfirmationNumber() {
        return this.orderConfirmationNumber;
    }

    public final String getProductTypeId() {
        return this.productTypeId;
    }

    public final String getVisualId() {
        return this.visualId;
    }

    public int hashCode() {
        int iHashCode = ((((this.visualId.hashCode() * 31) + this.orderConfirmationNumber.hashCode()) * 31) + this.productTypeId.hashCode()) * 31;
        String str = this.alternativeProductTypeId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "AnnualPassInfoEntitlement(visualId=" + this.visualId + ", orderConfirmationNumber=" + this.orderConfirmationNumber + ", productTypeId=" + this.productTypeId + ", alternativeProductTypeId=" + this.alternativeProductTypeId + ")";
    }
}

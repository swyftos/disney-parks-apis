package com.disney.wdpro.facialpass.service.models;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/facialpass/service/models/AnnualPassInfoResponse;", "Lcom/disney/wdpro/facialpass/service/models/BaseResponse;", "entitlement", "Lcom/disney/wdpro/facialpass/service/models/AnnualPassInfoEntitlement;", "productInstance", "Lcom/disney/wdpro/facialpass/service/models/ProductInstanceData;", "<init>", "(Lcom/disney/wdpro/facialpass/service/models/AnnualPassInfoEntitlement;Lcom/disney/wdpro/facialpass/service/models/ProductInstanceData;)V", "getEntitlement", "()Lcom/disney/wdpro/facialpass/service/models/AnnualPassInfoEntitlement;", "getProductInstance", "()Lcom/disney/wdpro/facialpass/service/models/ProductInstanceData;", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "facial-pass_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnnualPassInfoResponse extends BaseResponse {
    private final AnnualPassInfoEntitlement entitlement;
    private final ProductInstanceData productInstance;

    public AnnualPassInfoResponse(AnnualPassInfoEntitlement entitlement, ProductInstanceData productInstance) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(productInstance, "productInstance");
        this.entitlement = entitlement;
        this.productInstance = productInstance;
    }

    public static /* synthetic */ AnnualPassInfoResponse copy$default(AnnualPassInfoResponse annualPassInfoResponse, AnnualPassInfoEntitlement annualPassInfoEntitlement, ProductInstanceData productInstanceData, int i, Object obj) {
        if ((i & 1) != 0) {
            annualPassInfoEntitlement = annualPassInfoResponse.entitlement;
        }
        if ((i & 2) != 0) {
            productInstanceData = annualPassInfoResponse.productInstance;
        }
        return annualPassInfoResponse.copy(annualPassInfoEntitlement, productInstanceData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AnnualPassInfoEntitlement getEntitlement() {
        return this.entitlement;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ProductInstanceData getProductInstance() {
        return this.productInstance;
    }

    public final AnnualPassInfoResponse copy(AnnualPassInfoEntitlement entitlement, ProductInstanceData productInstance) {
        Intrinsics.checkNotNullParameter(entitlement, "entitlement");
        Intrinsics.checkNotNullParameter(productInstance, "productInstance");
        return new AnnualPassInfoResponse(entitlement, productInstance);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnualPassInfoResponse)) {
            return false;
        }
        AnnualPassInfoResponse annualPassInfoResponse = (AnnualPassInfoResponse) other;
        return Intrinsics.areEqual(this.entitlement, annualPassInfoResponse.entitlement) && Intrinsics.areEqual(this.productInstance, annualPassInfoResponse.productInstance);
    }

    public final AnnualPassInfoEntitlement getEntitlement() {
        return this.entitlement;
    }

    public final ProductInstanceData getProductInstance() {
        return this.productInstance;
    }

    public int hashCode() {
        return (this.entitlement.hashCode() * 31) + this.productInstance.hashCode();
    }

    public String toString() {
        return "AnnualPassInfoResponse(entitlement=" + this.entitlement + ", productInstance=" + this.productInstance + ")";
    }
}

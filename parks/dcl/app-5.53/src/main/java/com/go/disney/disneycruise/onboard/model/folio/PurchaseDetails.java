package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PurchaseDetails.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/PurchaseDetails;", "", "description", "", "itemDetails", "", "Lcom/go/disney/disneycruise/onboard/model/folio/ItemDetail;", "serviceTime", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getItemDetails", "()Ljava/util/List;", "setItemDetails", "(Ljava/util/List;)V", "getServiceTime", "()Ljava/util/Date;", "setServiceTime", "(Ljava/util/Date;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class PurchaseDetails {
    private String description;
    private List<ItemDetail> itemDetails;
    private Date serviceTime;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurchaseDetails copy$default(PurchaseDetails purchaseDetails, String str, List list, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = purchaseDetails.description;
        }
        if ((i & 2) != 0) {
            list = purchaseDetails.itemDetails;
        }
        if ((i & 4) != 0) {
            date = purchaseDetails.serviceTime;
        }
        return purchaseDetails.copy(str, list, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<ItemDetail> component2() {
        return this.itemDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getServiceTime() {
        return this.serviceTime;
    }

    public final PurchaseDetails copy(String description, List<ItemDetail> itemDetails, Date serviceTime) {
        return new PurchaseDetails(description, itemDetails, serviceTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PurchaseDetails)) {
            return false;
        }
        PurchaseDetails purchaseDetails = (PurchaseDetails) other;
        return Intrinsics.areEqual(this.description, purchaseDetails.description) && Intrinsics.areEqual(this.itemDetails, purchaseDetails.itemDetails) && Intrinsics.areEqual(this.serviceTime, purchaseDetails.serviceTime);
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ItemDetail> list = this.itemDetails;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Date date = this.serviceTime;
        return iHashCode2 + (date != null ? date.hashCode() : 0);
    }

    public String toString() {
        return "PurchaseDetails(description=" + this.description + ", itemDetails=" + this.itemDetails + ", serviceTime=" + this.serviceTime + ")";
    }

    public PurchaseDetails(String str, List<ItemDetail> list, Date date) {
        this.description = str;
        this.itemDetails = list;
        this.serviceTime = date;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final List<ItemDetail> getItemDetails() {
        return this.itemDetails;
    }

    public final void setItemDetails(List<ItemDetail> list) {
        this.itemDetails = list;
    }

    public final Date getServiceTime() {
        return this.serviceTime;
    }

    public final void setServiceTime(Date date) {
        this.serviceTime = date;
    }
}

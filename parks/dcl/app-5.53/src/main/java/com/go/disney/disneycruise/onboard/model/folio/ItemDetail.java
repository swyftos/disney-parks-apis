package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItemDetail.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jh\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\nHÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010%\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u00066"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/ItemDetail;", "", "cabin", "", "discounts", "", "Lcom/go/disney/disneycruise/onboard/model/folio/Discount;", "personName", "productName", "quantity", "", "totalPrice", "", "productId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;)V", "getCabin", "()Ljava/lang/String;", "setCabin", "(Ljava/lang/String;)V", "getDiscounts", "()Ljava/util/List;", "setDiscounts", "(Ljava/util/List;)V", "getPersonName", "setPersonName", "getProductName", "setProductName", "getQuantity", "()Ljava/lang/Integer;", "setQuantity", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTotalPrice", "()Ljava/lang/Double;", "setTotalPrice", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getProductId", "setProductId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;)Lcom/go/disney/disneycruise/onboard/model/folio/ItemDetail;", "equals", "", "other", "hashCode", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class ItemDetail {
    private String cabin;
    private List<Discount> discounts;
    private String personName;
    private String productId;
    private String productName;
    private Integer quantity;
    private Double totalPrice;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemDetail copy$default(ItemDetail itemDetail, String str, List list, String str2, String str3, Integer num, Double d, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = itemDetail.cabin;
        }
        if ((i & 2) != 0) {
            list = itemDetail.discounts;
        }
        if ((i & 4) != 0) {
            str2 = itemDetail.personName;
        }
        if ((i & 8) != 0) {
            str3 = itemDetail.productName;
        }
        if ((i & 16) != 0) {
            num = itemDetail.quantity;
        }
        if ((i & 32) != 0) {
            d = itemDetail.totalPrice;
        }
        if ((i & 64) != 0) {
            str4 = itemDetail.productId;
        }
        Double d2 = d;
        String str5 = str4;
        Integer num2 = num;
        String str6 = str2;
        return itemDetail.copy(str, list, str6, str3, num2, d2, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCabin() {
        return this.cabin;
    }

    public final List<Discount> component2() {
        return this.discounts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPersonName() {
        return this.personName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductName() {
        return this.productName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final ItemDetail copy(String cabin, List<Discount> discounts, String personName, String productName, Integer quantity, Double totalPrice, String productId) {
        return new ItemDetail(cabin, discounts, personName, productName, quantity, totalPrice, productId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemDetail)) {
            return false;
        }
        ItemDetail itemDetail = (ItemDetail) other;
        return Intrinsics.areEqual(this.cabin, itemDetail.cabin) && Intrinsics.areEqual(this.discounts, itemDetail.discounts) && Intrinsics.areEqual(this.personName, itemDetail.personName) && Intrinsics.areEqual(this.productName, itemDetail.productName) && Intrinsics.areEqual(this.quantity, itemDetail.quantity) && Intrinsics.areEqual(this.totalPrice, itemDetail.totalPrice) && Intrinsics.areEqual(this.productId, itemDetail.productId);
    }

    public int hashCode() {
        String str = this.cabin;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Discount> list = this.discounts;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.personName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.quantity;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.totalPrice;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.productId;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ItemDetail(cabin=" + this.cabin + ", discounts=" + this.discounts + ", personName=" + this.personName + ", productName=" + this.productName + ", quantity=" + this.quantity + ", totalPrice=" + this.totalPrice + ", productId=" + this.productId + ")";
    }

    public ItemDetail(String str, List<Discount> list, String str2, String str3, Integer num, Double d, String str4) {
        this.cabin = str;
        this.discounts = list;
        this.personName = str2;
        this.productName = str3;
        this.quantity = num;
        this.totalPrice = d;
        this.productId = str4;
    }

    public final String getCabin() {
        return this.cabin;
    }

    public final void setCabin(String str) {
        this.cabin = str;
    }

    public final List<Discount> getDiscounts() {
        return this.discounts;
    }

    public final void setDiscounts(List<Discount> list) {
        this.discounts = list;
    }

    public final String getPersonName() {
        return this.personName;
    }

    public final void setPersonName(String str) {
        this.personName = str;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final void setProductName(String str) {
        this.productName = str;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final void setQuantity(Integer num) {
        this.quantity = num;
    }

    public final Double getTotalPrice() {
        return this.totalPrice;
    }

    public final void setTotalPrice(Double d) {
        this.totalPrice = d;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }
}

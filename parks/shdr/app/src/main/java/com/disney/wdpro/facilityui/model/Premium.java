package com.disney.wdpro.facilityui.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u00108\u001a\u0004\u0018\u00010\u0005J\b\u00109\u001a\u00020\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\"\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R \u0010/\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0007\"\u0004\b1\u0010\tR \u00102\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0007\"\u0004\b4\u0010\tR\u001c\u00105\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0007\"\u0004\b7\u0010\t¨\u0006:"}, d2 = {"Lcom/disney/wdpro/facilityui/model/Premium;", "Ljava/io/Serializable;", "<init>", "()V", "productTypeId", "", "getProductTypeId", "()Ljava/lang/String;", "setProductTypeId", "(Ljava/lang/String;)V", "categoryId", "getCategoryId", "setCategoryId", "price", "getPrice", "setPrice", "minPrice", "getMinPrice", "setMinPrice", "maxPrice", "getMaxPrice", "setMaxPrice", "availableCount", "", "getAvailableCount", "()I", "setAvailableCount", "(I)V", "inventoryAvailable", "", "getInventoryAvailable", "()Z", "setInventoryAvailable", "(Z)V", "description", "Lcom/disney/wdpro/facilityui/model/Description;", "getDescription", "()Lcom/disney/wdpro/facilityui/model/Description;", "setDescription", "(Lcom/disney/wdpro/facilityui/model/Description;)V", "facilities", "", "Lcom/disney/wdpro/facilityui/model/PremiumFacility;", "getFacilities", "()Ljava/util/List;", "setFacilities", "(Ljava/util/List;)V", "plu", "getPlu", "setPlu", "facilityId", "getFacilityId", "setFacilityId", "promotionTag", "getPromotionTag", "setPromotionTag", "getGroupTag", "toString", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Premium implements Serializable {
    private int availableCount;
    private String categoryId;

    @SerializedName("descriptions")
    private Description description;
    private List<PremiumFacility> facilities;

    @SerializedName("facilityId")
    private String facilityId;
    private boolean inventoryAvailable;
    private String maxPrice;
    private String minPrice;

    @SerializedName("plu")
    private String plu;

    @SerializedName("price")
    private String price;
    private String productTypeId;
    private String promotionTag;

    public final int getAvailableCount() {
        return this.availableCount;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final Description getDescription() {
        return this.description;
    }

    public final List<PremiumFacility> getFacilities() {
        return this.facilities;
    }

    public final String getFacilityId() {
        return this.facilityId;
    }

    public final String getGroupTag() {
        DescriptionDetail groupTag;
        Description description = this.description;
        if (description == null || (groupTag = description.getGroupTag()) == null) {
            return null;
        }
        return groupTag.getText();
    }

    public final boolean getInventoryAvailable() {
        return this.inventoryAvailable;
    }

    public final String getMaxPrice() {
        return this.maxPrice;
    }

    public final String getMinPrice() {
        return this.minPrice;
    }

    public final String getPlu() {
        return this.plu;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getProductTypeId() {
        return this.productTypeId;
    }

    public final String getPromotionTag() {
        return this.promotionTag;
    }

    public final void setAvailableCount(int i) {
        this.availableCount = i;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setDescription(Description description) {
        this.description = description;
    }

    public final void setFacilities(List<PremiumFacility> list) {
        this.facilities = list;
    }

    public final void setFacilityId(String str) {
        this.facilityId = str;
    }

    public final void setInventoryAvailable(boolean z) {
        this.inventoryAvailable = z;
    }

    public final void setMaxPrice(String str) {
        this.maxPrice = str;
    }

    public final void setMinPrice(String str) {
        this.minPrice = str;
    }

    public final void setPlu(String str) {
        this.plu = str;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setProductTypeId(String str) {
        this.productTypeId = str;
    }

    public final void setPromotionTag(String str) {
        this.promotionTag = str;
    }

    public String toString() {
        return this.productTypeId + this.categoryId;
    }
}

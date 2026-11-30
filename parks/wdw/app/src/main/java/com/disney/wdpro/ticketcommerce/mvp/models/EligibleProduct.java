package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.google.common.base.p;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public class EligibleProduct implements Parcelable, Cloneable {
    public static final Parcelable.Creator<EligibleProduct> CREATOR = new Parcelable.Creator<EligibleProduct>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EligibleProduct createFromParcel(Parcel parcel) {
            return new EligibleProduct(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EligibleProduct[] newArray(int i) {
            return new EligibleProduct[i];
        }
    };
    private AddOn addOn;
    private String affiliationKey;
    private Map<String, String> entitlementMap;
    private String facilityId;
    private boolean flex;
    private List<ImportantDetails> importantDetailsList;
    private p<Boolean> isStopSale;
    private boolean maxPass;
    private ProductPricing modificationPricing;
    private String name;
    private int numberOfDays;
    private String park;
    private List<String> policyIds;
    private String productInstanceId;
    private String serviceFormattedValidityEndDate;
    private String serviceFormattedValidityStartDate;
    private String sku;
    private p<String> ticketTypeName;
    private Date validityEndDate;
    private Date validityStartDate;

    public EligibleProduct() {
        this.importantDetailsList = q1.i();
        this.policyIds = q1.i();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof EligibleProduct)) {
            return false;
        }
        EligibleProduct eligibleProduct = (EligibleProduct) obj;
        return isSameEntitlementMap(eligibleProduct) && this.validityStartDate.equals(eligibleProduct.getValidityStartDate());
    }

    public AddOn getAddOn() {
        return this.addOn;
    }

    public String getAffiliationKey() {
        return this.affiliationKey;
    }

    public Map<String, String> getEntitlementMap() {
        return this.entitlementMap;
    }

    public String getFacilityId() {
        return this.facilityId;
    }

    public List<ImportantDetails> getImportantDetailsList() {
        return this.importantDetailsList;
    }

    public ProductPricing getModificationPricing() {
        return this.modificationPricing;
    }

    public String getName() {
        return this.name;
    }

    public int getNumberOfDays() {
        return this.numberOfDays;
    }

    public String getPark() {
        return this.park;
    }

    public List<String> getPolicyIds() {
        return this.policyIds;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public String getServiceFormattedValidityEndDate() {
        return this.serviceFormattedValidityEndDate;
    }

    public String getServiceFormattedValidityStartDate() {
        return this.serviceFormattedValidityStartDate;
    }

    public String getSku() {
        return this.sku;
    }

    public p<String> getTicketTypeName() {
        return this.ticketTypeName;
    }

    public Date getValidityEndDate() {
        Date date = this.validityEndDate;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public Date getValidityStartDate() {
        Date date = this.validityStartDate;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public boolean hasSameAddOnId(EligibleProduct eligibleProduct) {
        return hasSameAddOnId(eligibleProduct.getAddOn().getId());
    }

    public int hashCode() {
        String str = this.productInstanceId;
        return (str == null || this.validityStartDate == null) ? super.hashCode() : str.hashCode() + this.validityStartDate.hashCode();
    }

    public boolean isFlex() {
        return this.flex;
    }

    public boolean isMaxPass() {
        return this.maxPass;
    }

    public boolean isSameEntitlementMap(EligibleProduct eligibleProduct) {
        Map<String, String> map;
        if (eligibleProduct.getEntitlementMap() == null || (map = this.entitlementMap) == null) {
            return true;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!entry.getValue().equals(eligibleProduct.entitlementMap.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public boolean isSameFacilityId(EligibleProduct eligibleProduct) {
        return y.b(this.facilityId) ? y.b(eligibleProduct.getFacilityId()) : this.facilityId.equals(eligibleProduct.getFacilityId());
    }

    public p<Boolean> isStopSale() {
        p<Boolean> pVar = this.isStopSale;
        return pVar == null ? p.a() : pVar;
    }

    public void setAddOn(AddOn addOn) {
        this.addOn = addOn;
    }

    public void setAffiliationKey(String str) {
        this.affiliationKey = str;
    }

    public void setEntitlementMap(Map<String, String> map) {
        this.entitlementMap = map;
    }

    public void setFacilityId(String str) {
        this.facilityId = str;
    }

    public void setFlex(boolean z) {
        this.flex = z;
    }

    public void setImportantDetailsList(List<ImportantDetails> list) {
        this.importantDetailsList = list;
    }

    public void setMaxPass(boolean z) {
        this.maxPass = z;
    }

    public void setModificationPricing(ProductPricing productPricing) {
        this.modificationPricing = productPricing;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNumberOfDays(int i) {
        this.numberOfDays = i;
    }

    public void setPark(String str) {
        this.park = str;
    }

    public void setPolicyIds(List<String> list) {
        this.policyIds = list;
    }

    public void setProductInstanceId(String str) {
        this.productInstanceId = str;
    }

    public void setServiceFormattedValidityEndDate(String str) {
        this.serviceFormattedValidityEndDate = str;
    }

    public void setServiceFormattedValidityStartDate(String str) {
        this.serviceFormattedValidityStartDate = str;
    }

    public void setSku(String str) {
        this.sku = str;
    }

    public void setStopSale(p<Boolean> pVar) {
        this.isStopSale = pVar;
    }

    public void setTicketTypeName(p<String> pVar) {
        this.ticketTypeName = pVar;
    }

    public void setValidityEndDate(Date date) {
        this.validityEndDate = date != null ? new Date(date.getTime()) : null;
    }

    public void setValidityStartDate(Date date) {
        this.validityStartDate = date != null ? new Date(date.getTime()) : null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.productInstanceId);
        parcel.writeString(this.name);
        parcel.writeString(this.affiliationKey);
        parcel.writeInt(this.numberOfDays);
        parcel.writeByte(this.maxPass ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.flex ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.modificationPricing, i);
        parcel.writeValue(this.entitlementMap);
        parcel.writeParcelable(this.addOn, i);
        Date date = this.validityStartDate;
        parcel.writeLong(date != null ? date.getTime() : 0L);
        Date date2 = this.validityEndDate;
        parcel.writeLong(date2 != null ? date2.getTime() : 0L);
        parcel.writeString(this.serviceFormattedValidityStartDate);
        parcel.writeString(this.serviceFormattedValidityEndDate);
        parcel.writeList(this.importantDetailsList);
        parcel.writeStringList(this.policyIds);
        parcel.writeString(this.sku);
        parcel.writeString(this.park);
        parcel.writeString(this.facilityId);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public EligibleProduct m42clone() {
        EligibleProduct eligibleProduct = new EligibleProduct();
        eligibleProduct.setFlex(this.flex);
        eligibleProduct.setProductInstanceId(this.productInstanceId);
        eligibleProduct.setAddOn(this.addOn);
        eligibleProduct.setEntitlementMap(this.entitlementMap);
        eligibleProduct.setMaxPass(this.maxPass);
        eligibleProduct.setModificationPricing(this.modificationPricing);
        eligibleProduct.setName(this.name);
        eligibleProduct.setNumberOfDays(this.numberOfDays);
        eligibleProduct.setValidityEndDate(this.validityEndDate);
        eligibleProduct.setValidityStartDate(this.validityStartDate);
        eligibleProduct.setServiceFormattedValidityStartDate(this.serviceFormattedValidityStartDate);
        eligibleProduct.setServiceFormattedValidityEndDate(this.serviceFormattedValidityEndDate);
        eligibleProduct.setImportantDetailsList(this.importantDetailsList);
        eligibleProduct.setPolicyIds(this.policyIds);
        eligibleProduct.setAffiliationKey(this.affiliationKey);
        eligibleProduct.setSku(this.sku);
        eligibleProduct.setFacilityId(this.facilityId);
        eligibleProduct.setPark(this.park);
        eligibleProduct.setStopSale(this.isStopSale);
        eligibleProduct.setTicketTypeName(this.ticketTypeName);
        return eligibleProduct;
    }

    public boolean hasSameAddOnId(String str) {
        return y.b(getAddOn().getId()) ? y.b(str) : getAddOn().getId().equals(str);
    }

    protected EligibleProduct(Parcel parcel) {
        this.importantDetailsList = q1.i();
        this.policyIds = q1.i();
        this.productInstanceId = parcel.readString();
        this.name = parcel.readString();
        this.affiliationKey = parcel.readString();
        this.numberOfDays = parcel.readInt();
        this.maxPass = parcel.readByte() != 0;
        this.flex = parcel.readByte() != 0;
        this.modificationPricing = (ProductPricing) parcel.readParcelable(ProductPricing.class.getClassLoader());
        this.entitlementMap = (Map) parcel.readValue(String.class.getClassLoader());
        this.addOn = (AddOn) parcel.readParcelable(AddOn.class.getClassLoader());
        this.validityStartDate = new Date(parcel.readLong());
        this.validityEndDate = new Date(parcel.readLong());
        this.serviceFormattedValidityStartDate = parcel.readString();
        this.serviceFormattedValidityEndDate = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.importantDetailsList = arrayList;
        parcel.readList(arrayList, ImportantDetails.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.policyIds = arrayList2;
        parcel.readStringList(arrayList2);
        this.sku = parcel.readString();
        this.park = parcel.readString();
        this.facilityId = parcel.readString();
    }

    public static class AddOn implements Parcelable {
        public static final Parcelable.Creator<AddOn> CREATOR = new Parcelable.Creator<AddOn>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct.AddOn.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AddOn createFromParcel(Parcel parcel) {
                return new AddOn(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AddOn[] newArray(int i) {
                return new AddOn[i];
            }
        };
        private String alternativeName;
        private String description;
        private String disclaimer;
        private String id;
        private String name;
        private String trackName;

        public AddOn(String str, String str2, String str3, String str4, String str5) {
            this.id = str;
            this.name = str2;
            this.description = str3;
            this.trackName = str4;
            this.disclaimer = str5;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getAlternativeName() {
            return this.alternativeName;
        }

        public String getDescription() {
            return this.description;
        }

        public String getDisclaimer() {
            return this.disclaimer;
        }

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getTrackName() {
            return this.trackName;
        }

        public void setAlternativeName(String str) {
            this.alternativeName = str;
        }

        public void setDescription(String str) {
            this.description = str;
        }

        public void setDisclaimer(String str) {
            this.disclaimer = str;
        }

        public void setId(String str) {
            this.id = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTrackName(String str) {
            this.trackName = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.id);
            parcel.writeString(this.name);
            parcel.writeString(this.alternativeName);
            parcel.writeString(this.description);
            parcel.writeString(this.trackName);
            parcel.writeString(this.disclaimer);
        }

        protected AddOn(Parcel parcel) {
            this.id = parcel.readString();
            this.name = parcel.readString();
            this.alternativeName = parcel.readString();
            this.description = parcel.readString();
            this.trackName = parcel.readString();
            this.disclaimer = parcel.readString();
        }
    }
}

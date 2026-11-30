package com.disney.wdpro.ticketsandpasses.data.entitlements;

import android.os.Parcel;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Component;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ParkReservation;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ProductInstance;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.model.Category;
import com.google.common.base.p;
import com.google.common.collect.n1;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class BaseEntitlement implements Entitlement {
    private static final String DEFAULT_AGE_GROUP = "adult";
    private static final String DEFAULT_STATUS = "active";
    String alternateIdentifierSku;
    Category category;
    List<Component> components;
    String detailedName;
    List<ProductInstance.DiscountGroup> discountGroups;
    List<String> entitlementAddOns;
    String entitlementDaysClassification;
    String entitlementId;
    String entitlementName;
    boolean grayOutBarcode;
    String guestId;
    boolean hideAddToDevice;
    boolean hideReassignTicket;
    boolean hideTicketUsage;
    boolean hideValidDates;
    boolean isBundle;
    boolean isCertificate;
    boolean isDeletable;
    boolean isModifiable;
    boolean isParkHopper;
    boolean isReservationNotRequired;
    boolean isReservationPending;
    boolean isReservationRequired;
    boolean isShared;
    boolean isTransferable;
    String ownerId;
    List<ParkReservation> parkReservations;
    String productInstanceId;
    String productTypeId;
    p<String> sku;
    String status;
    int useCount;

    public static abstract class Builder {
        private String alternateIdentifierSku;
        private Category category;
        private List<Component> components;
        private String detailedName;
        private List<ProductInstance.DiscountGroup> discountGroups;
        private List<String> entitlementAddOns;
        private String entitlementDaysClassification;
        private String entitlementId;
        private String entitlementName;
        private boolean grayOutBarcode;
        private String guestId;
        private boolean hideAddToDevice;
        private boolean hideReassignTicket;
        private boolean hideTicketUsage;
        private boolean hideValidDates;
        private boolean isBundle;
        private boolean isCertificate;
        private boolean isDeletable;
        private boolean isModifiable;
        private boolean isParkHopper;
        private boolean isReservationNotRequired;
        private boolean isReservationPending;
        private boolean isReservationRequired;
        private boolean isShared;
        private boolean isTransferable;
        private String ownerId;
        private List<ParkReservation> parkReservations;
        private String productInstanceId;
        private String productTypeId;
        private String sku;
        private String status;
        private int useCount;

        public abstract Entitlement build();

        public Builder setAlternateIdentifierSku(String str) {
            this.alternateIdentifierSku = str;
            return this;
        }

        public Builder setCategory(Category category) {
            this.category = category;
            return this;
        }

        public Builder setComponents(List<Component> list) {
            this.components = list;
            return this;
        }

        public Builder setDetailedName(String str) {
            this.detailedName = str;
            return this;
        }

        public Builder setDiscountGroups(List<ProductInstance.DiscountGroup> list) {
            this.discountGroups = list;
            return this;
        }

        public Builder setEntitlementAddOns(List<String> list) {
            this.entitlementAddOns = list;
            return this;
        }

        public Builder setEntitlementDaysClassification(String str) {
            this.entitlementDaysClassification = str;
            return this;
        }

        public Builder setEntitlementId(String str) {
            this.entitlementId = str;
            return this;
        }

        public Builder setEntitlementName(String str) {
            this.entitlementName = str;
            return this;
        }

        public Builder setGrayOutBarcode(boolean z) {
            this.grayOutBarcode = z;
            return this;
        }

        public Builder setGuestId(String str) {
            this.guestId = str;
            return this;
        }

        public Builder setHideAddToDevice(boolean z) {
            this.hideAddToDevice = z;
            return this;
        }

        public Builder setHideReassignTicket(boolean z) {
            this.hideReassignTicket = z;
            return this;
        }

        public Builder setHideValidDates(boolean z) {
            this.hideValidDates = z;
            return this;
        }

        public Builder setIsBundle(boolean z) {
            this.isBundle = z;
            return this;
        }

        public Builder setIsCertificate(boolean z) {
            this.isCertificate = z;
            return this;
        }

        public Builder setIsDeletable(boolean z) {
            this.isDeletable = z;
            return this;
        }

        public Builder setIsModifiable(boolean z) {
            this.isModifiable = z;
            return this;
        }

        public Builder setIsParkHopper(boolean z) {
            this.isParkHopper = z;
            return this;
        }

        public Builder setIsShared(boolean z) {
            this.isShared = z;
            return this;
        }

        public Builder setIsTicketUsageHidden(boolean z) {
            this.hideTicketUsage = z;
            return this;
        }

        public Builder setIsTransferable(boolean z) {
            this.isTransferable = z;
            return this;
        }

        public Builder setOwnerId(String str) {
            this.ownerId = str;
            return this;
        }

        public Builder setParkReservations(List<ParkReservation> list) {
            this.parkReservations = list;
            return this;
        }

        public Builder setProductInstanceId(String str) {
            this.productInstanceId = str;
            return this;
        }

        public Builder setProductTypeId(String str) {
            this.productTypeId = str;
            return this;
        }

        public Builder setReservationNotRequired(boolean z) {
            this.isReservationNotRequired = z;
            return this;
        }

        public Builder setReservationPending(boolean z) {
            this.isReservationPending = z;
            return this;
        }

        public Builder setReservationRequired(boolean z) {
            this.isReservationRequired = z;
            return this;
        }

        public Builder setSku(String str) {
            this.sku = str;
            return this;
        }

        public Builder setStatus(String str) {
            this.status = str;
            return this;
        }

        public Builder setUseCount(int i) {
            this.useCount = i;
            return this;
        }
    }

    public BaseEntitlement(String str, String str2) {
        this.sku = p.a();
        this.entitlementId = str;
        this.entitlementName = str2;
        this.guestId = null;
        this.status = null;
        this.detailedName = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaseEntitlement)) {
            return false;
        }
        BaseEntitlement baseEntitlement = (BaseEntitlement) obj;
        if (!getType().equals(baseEntitlement.getType())) {
            return false;
        }
        String str = this.entitlementId;
        return str == null ? baseEntitlement.entitlementId == null : str.equals(baseEntitlement.entitlementId);
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getAlternateIdentifierSku() {
        return this.alternateIdentifierSku;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public Category getCategory() {
        return this.category;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public List<Component> getComponents() {
        return this.components;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getDetailedName() {
        return this.detailedName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public List<ProductInstance.DiscountGroup> getDiscountGroups() {
        return this.discountGroups;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public List<String> getEntitlementAddOns() {
        return this.entitlementAddOns;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getEntitlementDaysClassification() {
        return this.entitlementDaysClassification;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getEntitlementId() {
        return this.entitlementId;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getEntitlementName() {
        return this.entitlementName;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getGuestId() {
        return this.guestId;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getOwnerId() {
        return this.ownerId;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public List<ParkReservation> getParkReservations() {
        return this.parkReservations;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getProductTypeId() {
        return this.productTypeId;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getSku() {
        return this.sku.d() ? (String) this.sku.c() : "";
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public String getStatus() {
        return this.status;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public int getUseCount() {
        return this.useCount;
    }

    public int hashCode() {
        String str = this.entitlementId;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isAddToDeviceHidden() {
        return this.hideAddToDevice;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isBundle() {
        return this.isBundle;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isCertificate() {
        return this.isCertificate;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isDeletable() {
        return this.isDeletable;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isGrayOutBarcode() {
        return this.grayOutBarcode;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isHideReassignTicket() {
        return this.hideReassignTicket;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isModifiable() {
        return this.isModifiable;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isParkHopper() {
        return this.isParkHopper;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isReservationNotRequired() {
        return this.isReservationNotRequired;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isReservationPending() {
        return this.isReservationPending;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isReservationRequired() {
        return this.isReservationRequired;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isShared() {
        return this.isShared;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isTicketUsageHidden() {
        return this.hideTicketUsage;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isTransferable() {
        return this.isTransferable;
    }

    @Override // com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement
    public boolean isValidDatesHidden() {
        return this.hideValidDates;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.entitlementId);
        parcel.writeString(this.entitlementName);
        parcel.writeStringList(this.entitlementAddOns);
        parcel.writeString(this.guestId);
        parcel.writeString(this.status);
        parcel.writeString(this.detailedName);
        parcel.writeString((String) this.sku.c());
        parcel.writeInt(this.isTransferable ? 1 : 0);
        parcel.writeInt(this.isDeletable ? 1 : 0);
        parcel.writeInt(this.isModifiable ? 1 : 0);
        parcel.writeInt(this.isShared ? 1 : 0);
        parcel.writeInt(this.hideAddToDevice ? 1 : 0);
        parcel.writeInt(this.hideValidDates ? 1 : 0);
        parcel.writeInt(this.hideTicketUsage ? 1 : 0);
        parcel.writeInt(this.useCount);
        parcel.writeString(this.alternateIdentifierSku);
        parcel.writeString(this.productInstanceId);
        parcel.writeString(this.productTypeId);
        parcel.writeList(this.discountGroups);
        parcel.writeInt(this.isCertificate ? 1 : 0);
        parcel.writeInt(this.hideReassignTicket ? 1 : 0);
        parcel.writeInt(this.isReservationRequired ? 1 : 0);
        parcel.writeInt(this.isReservationNotRequired ? 1 : 0);
        parcel.writeInt(this.isReservationPending ? 1 : 0);
        parcel.writeString(this.entitlementDaysClassification);
        parcel.writeString(this.ownerId);
        parcel.writeInt(this.isParkHopper ? 1 : 0);
        parcel.writeList(this.parkReservations);
        parcel.writeInt(this.isBundle ? 1 : 0);
        parcel.writeList(this.components);
    }

    public BaseEntitlement(String str, String str2, String str3) {
        this.sku = p.a();
        this.entitlementId = str;
        this.entitlementName = str2;
        this.guestId = str3;
        this.status = null;
        this.detailedName = str2;
    }

    public BaseEntitlement(Builder builder) {
        this.sku = p.a();
        this.entitlementId = builder.entitlementId;
        this.entitlementName = builder.entitlementName;
        this.entitlementAddOns = builder.entitlementAddOns;
        this.guestId = builder.guestId;
        this.status = builder.status != null ? builder.status : DEFAULT_STATUS;
        this.sku = p.b(builder.sku);
        this.detailedName = builder.detailedName != null ? builder.detailedName : this.entitlementName;
        this.isTransferable = builder.isTransferable;
        this.isDeletable = builder.isDeletable;
        this.isModifiable = builder.isModifiable;
        this.category = builder.category;
        this.isShared = builder.isShared;
        this.hideAddToDevice = builder.hideAddToDevice;
        this.grayOutBarcode = builder.grayOutBarcode;
        this.hideValidDates = builder.hideValidDates;
        this.useCount = builder.useCount;
        this.alternateIdentifierSku = builder.alternateIdentifierSku;
        this.productInstanceId = builder.productInstanceId;
        this.productTypeId = builder.productTypeId;
        this.discountGroups = builder.discountGroups;
        this.isCertificate = builder.isCertificate;
        this.hideReassignTicket = builder.hideReassignTicket;
        this.isReservationRequired = builder.isReservationRequired;
        this.isReservationNotRequired = builder.isReservationNotRequired;
        this.isReservationPending = builder.isReservationPending;
        this.entitlementDaysClassification = builder.entitlementDaysClassification;
        this.ownerId = builder.ownerId;
        this.hideTicketUsage = builder.hideTicketUsage;
        this.isParkHopper = builder.isParkHopper;
        this.parkReservations = builder.parkReservations;
        this.isBundle = builder.isBundle;
        this.components = builder.components;
    }

    public BaseEntitlement(Parcel parcel) {
        this.sku = p.a();
        this.entitlementId = parcel.readString();
        this.entitlementName = parcel.readString();
        if (this.entitlementAddOns == null) {
            this.entitlementAddOns = n1.i();
        }
        parcel.readStringList(this.entitlementAddOns);
        this.guestId = parcel.readString();
        this.status = parcel.readString();
        this.detailedName = parcel.readString();
        this.sku = p.b(parcel.readString());
        this.isTransferable = parcel.readInt() != 0;
        this.isDeletable = parcel.readInt() != 0;
        this.isModifiable = parcel.readInt() != 0;
        this.isShared = parcel.readInt() != 0;
        this.hideAddToDevice = parcel.readInt() != 0;
        this.hideValidDates = parcel.readInt() != 0;
        this.hideTicketUsage = parcel.readInt() != 0;
        this.useCount = parcel.readInt();
        this.alternateIdentifierSku = parcel.readString();
        this.productInstanceId = parcel.readString();
        this.productTypeId = parcel.readString();
        if (this.discountGroups == null) {
            this.discountGroups = n1.i();
        }
        parcel.readList(this.discountGroups, ProductInstance.DiscountGroup.class.getClassLoader());
        this.isCertificate = parcel.readInt() != 0;
        this.hideReassignTicket = parcel.readInt() != 0;
        this.isReservationRequired = parcel.readInt() != 0;
        this.isReservationNotRequired = parcel.readInt() != 0;
        this.isReservationPending = parcel.readInt() != 0;
        this.entitlementDaysClassification = parcel.readString();
        this.ownerId = parcel.readString();
        this.isParkHopper = parcel.readInt() != 0;
        if (this.parkReservations == null) {
            this.parkReservations = n1.i();
        }
        parcel.readList(this.parkReservations, ParkReservation.class.getClassLoader());
        this.isBundle = parcel.readInt() != 0;
        if (this.components == null) {
            this.components = n1.i();
        }
        parcel.readList(this.components, Component.class.getClassLoader());
    }
}

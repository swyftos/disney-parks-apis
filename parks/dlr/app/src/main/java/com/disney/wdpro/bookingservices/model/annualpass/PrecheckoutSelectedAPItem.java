package com.disney.wdpro.bookingservices.model.annualpass;

import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.service.model.PersonName;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public class PrecheckoutSelectedAPItem implements Serializable {
    private final p<AffiliationType> affiliationType;
    private final AgeGroup ageGroup;
    private final String avatarImageUrl;
    private final String birthdate;
    private final p<DemographicData> demographicData;
    private final String entitlementId;
    private final String guestId;
    private final String guestIdType;
    private final p<PersonName> guestName;
    private final boolean isConnectedGuest;
    private final String productInstanceId;
    private final String sku;
    private final String xid;

    public static class APItemBuilder {
        private AffiliationType affiliationType;
        private AgeGroup ageGroup;
        private String avatarImageUrl;
        private String birthdate;
        private DemographicData demographicData;
        private String entitlementId;
        private String guestId;
        private String guestIdType;
        private PersonName guestName;
        private boolean isConnectedGuest;
        private String productInstanceId;
        private String sku;
        private String xid;

        public PrecheckoutSelectedAPItem build() {
            s.e((y.b(this.productInstanceId) && y.b(this.sku)) ? false : true, "ProductInstanceId or sku needed");
            return new PrecheckoutSelectedAPItem(this);
        }

        public APItemBuilder setIsConnectedGuest(boolean z) {
            this.isConnectedGuest = z;
            return this;
        }

        public APItemBuilder withAffiliationType(AffiliationType affiliationType) {
            this.affiliationType = affiliationType;
            return this;
        }

        public APItemBuilder withAgeGroup(AgeGroup ageGroup) {
            this.ageGroup = ageGroup;
            return this;
        }

        public APItemBuilder withAvatarImageUrl(String str) {
            this.avatarImageUrl = str;
            return this;
        }

        public APItemBuilder withBirthdate(String str) {
            this.birthdate = str;
            return this;
        }

        public APItemBuilder withDemographicData(DemographicData demographicData) {
            this.demographicData = demographicData;
            return this;
        }

        public APItemBuilder withEntitlementId(String str) {
            this.entitlementId = str;
            return this;
        }

        public APItemBuilder withGuestInfo(String str, String str2) {
            this.guestId = str2;
            this.guestIdType = str;
            return this;
        }

        public APItemBuilder withGuestName(PersonName personName) {
            this.guestName = personName;
            return this;
        }

        public APItemBuilder withProductInstanceId(String str) {
            this.productInstanceId = str;
            return this;
        }

        public APItemBuilder withSku(String str) {
            this.sku = str;
            return this;
        }

        public APItemBuilder withXid(String str) {
            this.xid = str;
            return this;
        }
    }

    public PrecheckoutSelectedAPItem(APItemBuilder aPItemBuilder) {
        this.productInstanceId = aPItemBuilder.productInstanceId;
        this.sku = aPItemBuilder.sku;
        this.guestId = aPItemBuilder.guestId;
        this.guestIdType = aPItemBuilder.guestIdType;
        this.avatarImageUrl = aPItemBuilder.avatarImageUrl;
        this.guestName = p.b(aPItemBuilder.guestName);
        this.ageGroup = aPItemBuilder.ageGroup;
        this.birthdate = aPItemBuilder.birthdate;
        this.demographicData = p.b(aPItemBuilder.demographicData);
        this.affiliationType = p.b(aPItemBuilder.affiliationType);
        this.entitlementId = aPItemBuilder.entitlementId;
        this.xid = aPItemBuilder.xid;
        this.isConnectedGuest = aPItemBuilder.isConnectedGuest;
    }

    public p<AffiliationType> getAffiliationType() {
        return this.affiliationType;
    }

    public AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    public String getAvatarImageUrl() {
        return this.avatarImageUrl;
    }

    public String getBirthdate() {
        return this.birthdate;
    }

    public p<DemographicData> getDemographicData() {
        return this.demographicData;
    }

    public String getEntitlementId() {
        return this.entitlementId;
    }

    public String getGuestId() {
        return this.guestId;
    }

    public String getGuestIdType() {
        return this.guestIdType;
    }

    public p<PersonName> getGuestName() {
        return this.guestName;
    }

    public String getProductInstanceId() {
        return this.productInstanceId;
    }

    public String getSku() {
        return this.sku;
    }

    public String getXid() {
        return this.xid;
    }

    public boolean isConnectedGuest() {
        return this.isConnectedGuest;
    }
}

package com.disney.wdpro.park.dashboard.models;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.park.dashboard.DashboardConstants;
import com.disney.wdpro.park.model.LegalEntry;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class LicenseItem implements RecyclerViewType {
    private final LegalEntry eCommerceLicenseEntry;
    private final LegalEntry icpRecordEntry;
    private final LegalEntry publicInternetRecordEntry;

    public static class Builder {
        private LegalEntry eCommerceLicenseEntry;
        private LegalEntry icpRecordEntry;
        private LegalEntry publicInternetRecordEntry;

        public LicenseItem build() {
            return new LicenseItem(this);
        }

        public Builder withECommerceLicenseEntry(LegalEntry legalEntry) {
            this.eCommerceLicenseEntry = legalEntry;
            return this;
        }

        public Builder withIcpInternetRecordEntry(LegalEntry legalEntry) {
            this.icpRecordEntry = legalEntry;
            return this;
        }

        public Builder withPublicInternetRecordEntry(LegalEntry legalEntry) {
            this.publicInternetRecordEntry = legalEntry;
            return this;
        }
    }

    private LicenseItem(Builder builder) {
        this.icpRecordEntry = builder.icpRecordEntry;
        this.publicInternetRecordEntry = builder.publicInternetRecordEntry;
        this.eCommerceLicenseEntry = builder.eCommerceLicenseEntry;
    }

    public LegalEntry getECommerceLicenseEntry() {
        return this.eCommerceLicenseEntry;
    }

    public LegalEntry getIcpRecordEntry() {
        return this.icpRecordEntry;
    }

    public LegalEntry getPublicInternetRecordEntry() {
        return this.publicInternetRecordEntry;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return DashboardConstants.LICENSE_SECTION;
    }
}

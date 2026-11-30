package com.disney.wdpro.park.dashboard.models;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.park.dashboard.DashboardConstants;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class AboutAndPrivacyItem implements RecyclerViewType {
    private final NavigationEntry aboutNavigationEntry;
    private final NavigationEntry privacyLegalNavigationEntry;

    public static class Builder {
        private NavigationEntry aboutNavigationEntry;
        private NavigationEntry privacyLegalNavigationEntry;

        public AboutAndPrivacyItem build() {
            return new AboutAndPrivacyItem(this);
        }

        public Builder withAboutNavigationEntry(NavigationEntry navigationEntry) {
            this.aboutNavigationEntry = navigationEntry;
            return this;
        }

        public Builder withPrivacyAndLegalNavigationEntry(NavigationEntry navigationEntry) {
            this.privacyLegalNavigationEntry = navigationEntry;
            return this;
        }
    }

    private AboutAndPrivacyItem(Builder builder) {
        this.privacyLegalNavigationEntry = builder.privacyLegalNavigationEntry;
        this.aboutNavigationEntry = builder.aboutNavigationEntry;
    }

    public NavigationEntry getAboutNavigationEntry() {
        return this.aboutNavigationEntry;
    }

    public NavigationEntry getPrivacyLegalNavigationEntry() {
        return this.privacyLegalNavigationEntry;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return DashboardConstants.ABOUT_AND_PRIVACY_SECTION;
    }
}

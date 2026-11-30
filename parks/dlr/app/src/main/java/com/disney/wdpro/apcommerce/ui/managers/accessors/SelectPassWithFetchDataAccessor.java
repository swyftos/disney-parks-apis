package com.disney.wdpro.apcommerce.ui.managers.accessors;

import com.disney.wdpro.apcommerce.ui.managers.ResponseEvent;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.ticketsandpasses.service.model.evas.APBlockoutConfigurationCMSContent;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public interface SelectPassWithFetchDataAccessor extends FetchDataAccessor {

    public static class SelectPassResponse {
        String affiliationId;
        String affiliationTitle;
        List<AnnualPassItem> annualPassItemList;
        APBlockoutConfigurationCMSContent blockoutConfiguration;
        boolean sellableDataError;

        public SelectPassResponse(List<AnnualPassItem> list, String str, String str2, APBlockoutConfigurationCMSContent aPBlockoutConfigurationCMSContent) {
            this(list, str, str2, aPBlockoutConfigurationCMSContent, false);
        }

        public String getAffiliationId() {
            return this.affiliationId;
        }

        public String getAffiliationTitle() {
            return this.affiliationTitle;
        }

        public List<AnnualPassItem> getAnnualPassItems() {
            return this.annualPassItemList;
        }

        public APBlockoutConfigurationCMSContent getBlockoutConfiguration() {
            return this.blockoutConfiguration;
        }

        public boolean isSellableDataError() {
            return this.sellableDataError;
        }

        public SelectPassResponse(List<AnnualPassItem> list, String str, String str2, APBlockoutConfigurationCMSContent aPBlockoutConfigurationCMSContent, boolean z) {
            this.annualPassItemList = list;
            this.affiliationTitle = str;
            this.affiliationId = str2;
            this.blockoutConfiguration = aPBlockoutConfigurationCMSContent;
            this.sellableDataError = z;
        }
    }

    public static class SelectPassResponseEvent extends ResponseEvent<SelectPassResponse> {
    }

    String getSalesLandingHeaderDescription();

    String getSalesLandingHeaderTitle();

    void setProductIdForAssociation(String str);
}

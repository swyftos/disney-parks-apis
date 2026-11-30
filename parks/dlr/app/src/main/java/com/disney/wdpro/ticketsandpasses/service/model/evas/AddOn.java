package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class AddOn implements Serializable {
    private String name;
    private p<String> standardName = p.a();
    private p<String> mobilePriorityOrder = p.a();
    private p<String> mobileDescription = p.a();
    private p<String> fullPrice = p.a();
    private p<String> renewalPrice = p.a();
    private p<String> facilityId = p.a();
    private p<String> mobileShortDescription = p.a();
    private p<String> shortDescription = p.a();
    private p<String> shortDescriptionAnnualPass1 = p.a();
    private p<String> shortDescriptionAnnualPass2 = p.a();
    private p<String> mobileShortDescriptionLegal = p.a();
    private p<String> selectedName = p.a();
    private p<String> mobileStandardName = p.a();

    public String getDisplayName() {
        p<String> pVar = this.standardName;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getFacilityId() {
        p<String> pVar = this.facilityId;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getFullPrice() {
        p<String> pVar = this.fullPrice;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getMobileDescription() {
        return (String) this.mobileDescription.h();
    }

    public int getMobilePriorityOrder() {
        try {
            return Integer.parseInt((String) this.mobilePriorityOrder.h());
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public String getMobileStandardName() {
        if (this.mobileStandardName.d()) {
            return (String) this.mobileStandardName.h();
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    public String getRenewalPrice() {
        p<String> pVar = this.renewalPrice;
        return pVar == null ? "" : (String) pVar.g("");
    }

    public String getSelectedName() {
        p<String> pVar = this.selectedName;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getShortDescription() {
        return (String) this.shortDescription.h();
    }

    public String getShortDescriptionAnnualPass1() {
        p<String> pVar = this.shortDescriptionAnnualPass1;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getShortDescriptionAnnualPass2() {
        p<String> pVar = this.shortDescriptionAnnualPass2;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }

    public String getShortDescriptionLegal() {
        p<String> pVar = this.mobileShortDescriptionLegal;
        if (pVar == null) {
            return null;
        }
        return (String) pVar.h();
    }
}

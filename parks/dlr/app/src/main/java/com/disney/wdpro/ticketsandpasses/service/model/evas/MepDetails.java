package com.disney.wdpro.ticketsandpasses.service.model.evas;

import com.google.common.base.p;
import java.io.Serializable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class MepDetails implements Serializable {
    private static final long serialVersionUID = 1;
    private int admits;
    private String discount;
    private boolean hasPartnerPass;
    private p<String> partnerFirstName = p.a();
    private p<String> partnerLastName = p.a();
    private String passType;
    private String pernr;
    private boolean replacement;

    public int getAdmits() {
        return this.admits;
    }

    public String getDiscount() {
        return this.discount;
    }

    public String getPartnerFirstName() {
        return (String) this.partnerFirstName.h();
    }

    public String getPartnerLastName() {
        return (String) this.partnerLastName.h();
    }

    public String getPassType() {
        return this.passType;
    }

    public String getPernr() {
        return this.pernr;
    }

    public boolean isHasPartnerPass() {
        return this.hasPartnerPass;
    }

    public boolean isReplacement() {
        return this.replacement;
    }
}

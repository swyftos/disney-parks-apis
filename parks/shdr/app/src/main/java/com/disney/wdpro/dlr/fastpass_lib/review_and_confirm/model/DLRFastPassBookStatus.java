package com.disney.wdpro.dlr.fastpass_lib.review_and_confirm.model;

import com.disney.wdpro.dlr.fastpass_lib.common.model.DLRFastPassStandardParty;
import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class DLRFastPassBookStatus implements Serializable {
    private static final long serialVersionUID = 1;
    private Date categoryEndTime;
    private Date eligibleSelectionTime;
    private final boolean remainingSelections;
    private final DLRFastPassStandardParty standardParty;

    public DLRFastPassBookStatus(DLRFastPassStandardParty dLRFastPassStandardParty, boolean z, Date date, Date date2) {
        this.standardParty = dLRFastPassStandardParty;
        this.remainingSelections = z;
        this.eligibleSelectionTime = date;
        this.categoryEndTime = date2;
    }

    public Date getCategoryEndTime() {
        return this.categoryEndTime;
    }

    public Date getEligibleSelectionTime() {
        return this.eligibleSelectionTime;
    }

    public DLRFastPassStandardParty getStandardParty() {
        return this.standardParty;
    }

    public boolean hasRemainingSelections() {
        return this.remainingSelections;
    }

    public void setEligibleSelectionTime(Date date) {
        this.eligibleSelectionTime = date;
    }
}

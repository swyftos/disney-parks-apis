package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class PromoCodesRecyclerModel extends com.disney.wdpro.fnb.commons.adapter.b {
    private String errorCode;
    private int errorType;
    private String inputHint;
    private String invalidCode;
    private String nonEligibleCode;
    private String promoCode;
    private String sectionTitle;
    private boolean usePromoCodeForDisplay = true;

    public PromoCodesRecyclerModel(String str, int i, String str2, String str3, String str4, String str5, String str6) {
        this.promoCode = str;
        this.errorType = i;
        this.sectionTitle = str2;
        this.inputHint = str3;
        this.errorCode = str5;
        this.nonEligibleCode = str6;
        this.invalidCode = str4;
    }

    public void enableUsePromoCodeForDisplay() {
        this.usePromoCodeForDisplay = true;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public int getErrorType() {
        return this.errorType;
    }

    public String getInputHint() {
        return this.inputHint;
    }

    public String getInvalidCode() {
        return this.invalidCode;
    }

    public String getNonEligibleCode() {
        return this.nonEligibleCode;
    }

    public String getPromoCode() {
        return this.promoCode;
    }

    public String getSectionTitle() {
        return this.sectionTitle;
    }

    public int getViewType() {
        return OPPAdapterConstants.PROMOTIONS_INPUT_CODE_VIEW_TYPE;
    }

    public boolean isUsePromoCodeForDisplayAndReset() {
        boolean z = this.usePromoCodeForDisplay;
        this.usePromoCodeForDisplay = false;
        return z;
    }

    public void setPromoCode(String str) {
        this.promoCode = str;
    }

    public PromoCodesRecyclerModel() {
    }
}

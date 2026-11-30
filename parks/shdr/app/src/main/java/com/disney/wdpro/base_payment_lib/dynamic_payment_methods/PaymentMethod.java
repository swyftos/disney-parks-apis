package com.disney.wdpro.base_payment_lib.dynamic_payment_methods;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class PaymentMethod implements Serializable {
    private static final long serialVersionUID = 379519872;
    private boolean agencySpecific;
    private String blockReminder;
    private boolean blocked;
    private boolean enabled;
    private String icon;
    private Map<String, String> installmentFeeRatePerStage;
    private boolean lastSuccess;
    private String name;
    private String promotionContent;
    private boolean recommend;
    private String recommendContent;
    private boolean supportInstallment;
    private String supportedPeriods;
    private String title;

    public String getBlockReminder() {
        return this.blockReminder;
    }

    public String getIcon() {
        return this.icon;
    }

    public Map<String, String> getInstallmentFeeRatePerStage() {
        return this.installmentFeeRatePerStage;
    }

    public String getName() {
        return this.name;
    }

    public String getPromotionContent() {
        return this.promotionContent;
    }

    public String getRecommendContent() {
        return this.recommendContent;
    }

    public String getSupportedPeriods() {
        return this.supportedPeriods;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isAgencySpecific() {
        return this.agencySpecific;
    }

    public boolean isBlocked() {
        return this.blocked;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isLastSuccess() {
        return this.lastSuccess;
    }

    public boolean isRecommend() {
        return this.recommend;
    }

    public void setAgencySpecific(boolean z) {
        this.agencySpecific = z;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setSupportInstallment(boolean z) {
        this.supportInstallment = z;
    }

    public void setSupportedPeriods(String str) {
        this.supportedPeriods = str;
    }

    public boolean supportInstallment() {
        return this.supportInstallment;
    }
}

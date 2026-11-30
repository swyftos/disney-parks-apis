package com.disney.wdpro.base_payment_lib;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public enum PaymentType {
    CREDIT_CARD(99, false),
    CUP_QUICKPASS(6, true),
    ALIPAY(1, true),
    WECHATPAY(2, true),
    ALIPAY_HUABEI(5, true, true),
    ICBC_DOMESTIC_CARD(7, true),
    CUP_INSTALLMENT(8, true, true),
    FOREIGN_CARD(9, true),
    MOBILE_PAY(10, true);

    private String blockReminder;
    private boolean blocked;
    private boolean enable;
    private String icon;
    private Map<String, String> installmentFeeRate;
    private boolean lastSuccess;
    private int paymentType;
    private String promotionContent;
    private boolean recommend;
    private String recommendContent;
    private boolean supportInstallment;
    private String[] supportedPeriods;
    private String title;

    PaymentType(int i, boolean z) {
        this.paymentType = i;
        this.enable = z;
    }

    PaymentType(int i, boolean z, boolean z2) {
        this(i, z);
        this.supportInstallment = z2;
    }

    public static List<PaymentType> getPaymentTypes() {
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        for (PaymentType paymentType : values()) {
            if (paymentType.isEnable()) {
                arrayListNewArrayList.add(paymentType);
            }
        }
        return arrayListNewArrayList;
    }

    public String getBlockReminder() {
        return this.blockReminder;
    }

    public String getIcon() {
        return this.icon;
    }

    public Map<String, String> getInstallmentFeeRate() {
        return this.installmentFeeRate;
    }

    public int getPaymentType() {
        return this.paymentType;
    }

    public String getPromotionContent() {
        return this.promotionContent;
    }

    public String getRecommendContent() {
        return this.recommendContent;
    }

    public String[] getSupportedPeriods() {
        return this.supportedPeriods;
    }

    public String getTitle() {
        return this.title;
    }

    public void initInstallmentInfo() {
        this.supportInstallment = false;
        this.supportedPeriods = null;
        this.installmentFeeRate = null;
        this.promotionContent = null;
    }

    public boolean isBlocked() {
        return this.blocked;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isLastSuccess() {
        return this.lastSuccess;
    }

    public boolean isRecommend() {
        return this.recommend;
    }

    public void setBlockReminder(String str) {
        this.blockReminder = str;
    }

    public void setBlocked(boolean z) {
        this.blocked = z;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setInstallmentFeeRate(Map<String, String> map) {
        this.installmentFeeRate = map;
    }

    public void setLastSuccess(boolean z) {
        this.lastSuccess = z;
    }

    public void setPromotionContent(String str) {
        this.promotionContent = str;
    }

    public void setRecommend(boolean z) {
        this.recommend = z;
    }

    public void setRecommendContent(String str) {
        this.recommendContent = str;
    }

    public void setSupportInstallment(boolean z) {
        this.supportInstallment = z;
    }

    public void setSupportedPeriods(String[] strArr) {
        this.supportedPeriods = strArr;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public boolean supportInstallment() {
        return this.supportInstallment;
    }
}

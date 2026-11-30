package com.disney.wdpro.hybrid_framework.ui.manager;

import com.disney.wdpro.hybrid_framework.model.HybridPaymentCoupon;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PaymentDetail {
    private String clientIp;
    private ArrayList<HybridPaymentCoupon> coupons;
    private String deviceInfo;
    private String installmentPeriod;
    private final String payChannel;
    private final String payOption;
    private final String region;
    private Map<String, String> transExtendParams;

    public PaymentDetail(String str, String str2, String str3, String str4, String str5, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map, String str6) {
        this(str, str2, str3, str4, arrayList, map, str6);
        this.installmentPeriod = str5;
    }

    public PaymentDetail(String str, String str2, String str3, String str4, ArrayList<HybridPaymentCoupon> arrayList, Map<String, String> map, String str5) {
        this.region = str;
        this.payChannel = str2;
        this.payOption = str3;
        this.deviceInfo = str4;
        this.coupons = arrayList;
        this.transExtendParams = map;
        this.clientIp = str5;
    }
}

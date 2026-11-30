package com.disney.wdpro.hybrid_framework.model;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class ProductInfoModel implements Serializable {
    private static final String INSTALLMENT_SUPPORTED_VALUE = "1";
    private static final long serialVersionUID = 1;
    private String installmentSupported;
    private String operationType;
    private String orderSource;
    private String orderType;
    private String productCategory;
    private String productType;

    public ProductInfoModel(String str, String str2, String str3, String str4, String str5) {
        this.installmentSupported = str;
        this.productCategory = str2;
        this.productType = str3;
        this.operationType = str4;
        this.orderSource = str5;
    }

    public ProductInfoModel(String str, String str2, String str3, String str4, String str5, String str6) {
        this.installmentSupported = str;
        this.productCategory = str2;
        this.productType = str3;
        this.operationType = str4;
        this.orderSource = str5;
        this.orderType = str6;
    }

    public String getOperationType() {
        return this.operationType;
    }

    public String getOrderSource() {
        return this.orderSource;
    }

    public String getOrderType() {
        return this.orderType;
    }

    public String getProductCategory() {
        return this.productCategory;
    }

    public String getProductType() {
        return this.productType;
    }

    public boolean isInstallmentSupported() {
        return "1".equals(this.installmentSupported);
    }
}

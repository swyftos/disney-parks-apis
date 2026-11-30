package com.disney.wdpro.photopass.services.configuration;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;

/* JADX INFO: loaded from: classes34.dex */
public enum PhotoPassPark {
    WDW(CheckoutConstants.WDW_DESTINATION_CODE, "6", PhotoPassConstants.STORE_ID_VALUE, "pro_mobile"),
    DLR(CheckoutConstants.DLR_DESTINATION_CODE, "22", "dlr_mobile", "dlr_mobile");

    private final String appId;
    private final String contextId;
    private final String park;
    private final String storeId;

    PhotoPassPark(String str, String str2, String str3, String str4) {
        this.park = str;
        this.appId = str2;
        this.storeId = str3;
        this.contextId = str4;
    }

    public static PhotoPassPark from(String str) {
        for (PhotoPassPark photoPassPark : values()) {
            if (photoPassPark.name().equalsIgnoreCase(str)) {
                return photoPassPark;
            }
        }
        return WDW;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getContextId() {
        return this.contextId;
    }

    public String getPark() {
        return this.park;
    }

    public String getStoreId() {
        return this.storeId;
    }
}

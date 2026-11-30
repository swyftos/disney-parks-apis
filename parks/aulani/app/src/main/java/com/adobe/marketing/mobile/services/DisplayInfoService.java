package com.adobe.marketing.mobile.services;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
class DisplayInfoService implements DeviceInforming.DisplayInformation {
    private final DisplayMetrics displayMetrics;

    DisplayInfoService(DisplayMetrics displayMetrics) {
        this.displayMetrics = displayMetrics;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming.DisplayInformation
    public int getWidthPixels() {
        return this.displayMetrics.widthPixels;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming.DisplayInformation
    public int getHeightPixels() {
        return this.displayMetrics.heightPixels;
    }

    @Override // com.adobe.marketing.mobile.services.DeviceInforming.DisplayInformation
    public int getDensityDpi() {
        return this.displayMetrics.densityDpi;
    }
}

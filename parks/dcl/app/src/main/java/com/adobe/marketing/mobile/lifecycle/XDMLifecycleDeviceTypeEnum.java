package com.adobe.marketing.mobile.lifecycle;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes2.dex */
enum XDMLifecycleDeviceTypeEnum {
    MOBILE(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE),
    TABLET("tablet");

    private final String value;

    XDMLifecycleDeviceTypeEnum(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}

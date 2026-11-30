package com.adobe.marketing.mobile.lifecycle;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
enum XDMLifecycleEnvironmentTypeEnum {
    APPLICATION("application");

    private final String value;

    XDMLifecycleEnvironmentTypeEnum(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}

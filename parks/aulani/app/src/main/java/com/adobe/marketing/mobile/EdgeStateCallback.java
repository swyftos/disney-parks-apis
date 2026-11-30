package com.adobe.marketing.mobile;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
interface EdgeStateCallback {
    Map<String, Object> getImplementationDetails();

    String getLocationHint();

    void setLocationHint(String str, int i);
}

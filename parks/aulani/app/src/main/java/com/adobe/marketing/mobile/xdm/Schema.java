package com.adobe.marketing.mobile.xdm;

import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface Schema {
    String getDatasetIdentifier();

    String getSchemaIdentifier();

    String getSchemaVersion();

    Map<String, Object> serializeToXdm();
}

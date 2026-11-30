package com.adobe.marketing.mobile.xdm;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface Schema {
    String getDatasetIdentifier();

    String getSchemaIdentifier();

    String getSchemaVersion();

    Map<String, Object> serializeToXdm();
}

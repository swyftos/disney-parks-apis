package com.adobe.marketing.mobile.services.caching;

import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface CacheResult {
    InputStream getData();

    CacheExpiry getExpiry();

    Map<String, String> getMetadata();
}

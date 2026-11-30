package com.adobe.marketing.mobile.services.caching;

/* JADX INFO: loaded from: classes2.dex */
public interface CacheService {
    CacheResult get(String str, String str2);

    boolean remove(String str, String str2);

    boolean set(String str, String str2, CacheEntry cacheEntry);
}

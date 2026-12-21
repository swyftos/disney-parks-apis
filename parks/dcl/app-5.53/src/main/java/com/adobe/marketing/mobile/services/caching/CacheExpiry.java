package com.adobe.marketing.mobile.services.caching;

import java.util.Date;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class CacheExpiry {
    private final Date expiration;

    private CacheExpiry(Date date) {
        this.expiration = date;
    }

    public final Date getExpiration() {
        return this.expiration;
    }

    public static CacheExpiry after(long j) {
        return new CacheExpiry(new Date(System.currentTimeMillis() + j));
    }

    public static CacheExpiry at(Date date) {
        return new CacheExpiry(date);
    }

    public static CacheExpiry never() {
        return new CacheExpiry(null);
    }

    public boolean isExpired() {
        return this.expiration != null && System.currentTimeMillis() >= this.expiration.getTime();
    }
}

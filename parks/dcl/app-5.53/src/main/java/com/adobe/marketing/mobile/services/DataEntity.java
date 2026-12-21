package com.adobe.marketing.mobile.services;

import java.util.Date;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class DataEntity {
    private final String data;
    private final Date timestamp;
    private final String uniqueIdentifier;

    public DataEntity(String str) {
        this(UUID.randomUUID().toString(), new Date(), str);
    }

    public DataEntity(String str, Date date, String str2) {
        this.uniqueIdentifier = str;
        this.timestamp = date;
        this.data = str2;
    }

    public String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public Date getTimestamp() {
        return this.timestamp;
    }

    public String getData() {
        return this.data;
    }

    public String toString() {
        return "DataEntity{uniqueIdentifier='" + this.uniqueIdentifier + "', timeStamp=" + this.timestamp + ", data=" + this.data + '}';
    }
}

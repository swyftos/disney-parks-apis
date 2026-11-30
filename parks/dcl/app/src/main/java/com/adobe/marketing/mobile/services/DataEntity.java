package com.adobe.marketing.mobile.services;

import java.util.Date;
import java.util.UUID;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes2.dex */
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
        return "DataEntity{uniqueIdentifier='" + this.uniqueIdentifier + "', timeStamp=" + this.timestamp + ", data=" + this.data + AbstractJsonLexerKt.END_OBJ;
    }
}

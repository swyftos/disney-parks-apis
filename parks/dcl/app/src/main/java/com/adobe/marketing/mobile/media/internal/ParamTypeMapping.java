package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: compiled from: MediaCollectionConstants.java */
/* JADX INFO: loaded from: classes2.dex */
class ParamTypeMapping {
    String key;
    Type type;

    /* JADX INFO: compiled from: MediaCollectionConstants.java */
    enum Type {
        BOOLEAN,
        INTEGER,
        LONG,
        DOUBLE,
        STRING,
        MAP
    }

    ParamTypeMapping(String str, Type type) {
        this.key = str;
        this.type = type;
    }
}

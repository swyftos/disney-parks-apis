package com.adobe.marketing.mobile.media.internal;

/* JADX INFO: compiled from: MediaCollectionConstants.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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

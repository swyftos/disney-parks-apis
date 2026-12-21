package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.JSONUtils;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class Fleece {
    private static final String SUPPORTED_TYPES = "MutableDictionary, Dictionary, Map, MutableArray, Array, List, Blob, Date, String, Number, Boolean and null";

    private Fleece() {
    }

    static boolean willMutate(Object obj, MValue mValue, MCollection mCollection) {
        FLValue value = mValue.getValue();
        int type = value != null ? value.getType() : -1;
        return type == -1 || type == 6 || (obj instanceof Dictionary) || type == 5 || (obj instanceof Array) || !Objects.equals(obj, mValue.asNative(mCollection));
    }

    static Object toCBLObject(Object obj) {
        if (obj == null || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String) || (obj instanceof Blob) || (obj instanceof MutableArray) || (obj instanceof MutableDictionary)) {
            return obj;
        }
        if (obj instanceof Map) {
            return new MutableDictionary((Map<String, Object>) obj);
        }
        if (obj instanceof Dictionary) {
            return ((Dictionary) obj).toMutable();
        }
        if (obj instanceof List) {
            return new MutableArray((List<Object>) obj);
        }
        if (obj instanceof Array) {
            return ((Array) obj).toMutable();
        }
        if (obj instanceof Date) {
            return JSONUtils.toJSONString((Date) obj);
        }
        throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("InvalidCouchbaseObjType", obj.getClass().getSimpleName(), SUPPORTED_TYPES));
    }

    static Object toObject(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Dictionary) {
            return ((Dictionary) obj).toMap();
        }
        return obj instanceof Array ? ((Array) obj).toList() : obj;
    }
}

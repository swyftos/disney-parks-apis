package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.ClassUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class CBLConverter {
    private CBLConverter() {
    }

    static Number asNumber(Object obj) {
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        return (Number) ClassUtils.castOrNull(Number.class, obj);
    }

    static boolean asBoolean(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return ((obj instanceof Number) && ((Number) obj).intValue() == 0) ? false : true;
    }

    static int asInteger(MValue mValue, MCollection mCollection) {
        FLValue value = mValue.getValue();
        if (value != null) {
            return (int) value.asInt();
        }
        Number numberAsNumber = asNumber(mValue.asNative(mCollection));
        if (numberAsNumber != null) {
            return numberAsNumber.intValue();
        }
        return 0;
    }

    static long asLong(MValue mValue, MCollection mCollection) {
        FLValue value = mValue.getValue();
        if (value != null) {
            return value.asInt();
        }
        Number numberAsNumber = asNumber(mValue.asNative(mCollection));
        if (numberAsNumber != null) {
            return numberAsNumber.longValue();
        }
        return 0L;
    }

    static float asFloat(MValue mValue, MCollection mCollection) {
        FLValue value = mValue.getValue();
        if (value != null) {
            return value.asFloat();
        }
        Number numberAsNumber = asNumber(mValue.asNative(mCollection));
        if (numberAsNumber != null) {
            return numberAsNumber.floatValue();
        }
        return 0.0f;
    }

    static double asDouble(MValue mValue, MCollection mCollection) {
        FLValue value = mValue.getValue();
        if (value != null) {
            return value.asDouble();
        }
        Number numberAsNumber = asNumber(mValue.asNative(mCollection));
        if (numberAsNumber != null) {
            return numberAsNumber.doubleValue();
        }
        return 0.0d;
    }
}

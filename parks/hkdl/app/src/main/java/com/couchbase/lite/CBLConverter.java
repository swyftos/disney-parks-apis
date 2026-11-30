package com.couchbase.lite;

import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.fleece.MCollection;
import com.couchbase.lite.internal.fleece.MValue;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class CBLConverter {
    private CBLConverter() {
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

    static float asFloat(MValue mValue, MCollection mCollection) {
        FLValue value = mValue.getValue();
        if (value != null) {
            return value.asFloat();
        }
        Number numberAsNumber = asNumber(mValue.asNative(mCollection));
        return numberAsNumber != null ? numberAsNumber.floatValue() : BitmapDescriptorFactory.HUE_RED;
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

    static Number asNumber(Object obj) {
        return obj instanceof Boolean ? Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0) : (Number) ClassUtils.castOrNull(Number.class, obj);
    }
}

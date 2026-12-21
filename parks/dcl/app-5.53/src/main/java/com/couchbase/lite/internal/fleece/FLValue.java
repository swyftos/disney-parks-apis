package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.fleece.impl.NativeFLValue;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FLValue {
    private static final NativeImpl NATIVE_IMPL = new NativeFLValue();
    private final NativeImpl impl;
    private final long peer;

    public interface NativeImpl {
        long nAsArray(long j);

        boolean nAsBool(long j);

        byte[] nAsData(long j);

        long nAsDict(long j);

        double nAsDouble(long j);

        float nAsFloat(long j);

        long nAsInt(long j);

        String nAsString(long j);

        long nAsUnsigned(long j);

        long nFromData(long j, long j2);

        long nFromTrustedData(byte[] bArr);

        int nGetType(long j);

        boolean nIsDouble(long j);

        boolean nIsInteger(long j);

        boolean nIsUnsigned(long j);

        String nJson5toJson(String str) throws LiteCoreException;

        String nToJSON(long j);

        String nToJSON5(long j);

        String nToString(long j);
    }

    public static FLValue getFLValue(long j) {
        return new FLValue(NATIVE_IMPL, j);
    }

    public static Object toObject(FLValue fLValue) {
        return fLValue.asObject();
    }

    public static FLValue fromData(FLSliceResult fLSliceResult) {
        return fromData(NATIVE_IMPL, fLSliceResult);
    }

    public static FLValue fromData(NativeImpl nativeImpl, FLSliceResult fLSliceResult) {
        if (fLSliceResult == null) {
            return null;
        }
        long jNFromData = nativeImpl.nFromData(fLSliceResult.getBase(), fLSliceResult.getSize());
        if (jNFromData == 0) {
            return null;
        }
        return getFLValue(jNFromData);
    }

    public static FLValue fromData(byte[] bArr) {
        return fromData(NATIVE_IMPL, bArr);
    }

    public static FLValue fromData(NativeImpl nativeImpl, byte[] bArr) {
        return getFLValue(nativeImpl.nFromTrustedData(bArr));
    }

    public static String getJSONForJSON5(String str) throws LiteCoreException {
        return getJSONForJSON5(NATIVE_IMPL, str);
    }

    public static String getJSONForJSON5(NativeImpl nativeImpl, String str) throws LiteCoreException {
        return nativeImpl.nJson5toJson(str);
    }

    public FLValue(NativeImpl nativeImpl, long j) {
        this.impl = (NativeImpl) Preconditions.assertNotNull(nativeImpl, "impl");
        this.peer = Preconditions.assertNotZero(j, "peer");
    }

    public int getType() {
        return this.impl.nGetType(this.peer);
    }

    public boolean isNumber() {
        return getType() == 2;
    }

    public boolean isInteger() {
        return this.impl.nIsInteger(this.peer);
    }

    public boolean isUnsigned() {
        return this.impl.nIsUnsigned(this.peer);
    }

    public boolean isDouble() {
        return this.impl.nIsDouble(this.peer);
    }

    public String toStr() {
        return this.impl.nToString(this.peer);
    }

    public String toJSON() {
        return this.impl.nToJSON(this.peer);
    }

    public String toJSON5() {
        return this.impl.nToJSON5(this.peer);
    }

    public byte[] asData() {
        return this.impl.nAsData(this.peer);
    }

    public boolean asBool() {
        return this.impl.nAsBool(this.peer);
    }

    public long asInt() {
        return this.impl.nAsInt(this.peer);
    }

    public long asUnsigned() {
        return this.impl.nAsUnsigned(this.peer);
    }

    public float asFloat() {
        return this.impl.nAsFloat(this.peer);
    }

    public double asDouble() {
        return this.impl.nAsDouble(this.peer);
    }

    public String asString() {
        return this.impl.nAsString(this.peer);
    }

    public List<Object> asArray() {
        return asFLArray().asArray();
    }

    public <T> List<T> asTypedArray() {
        return asFLArray().asTypedArray();
    }

    public FLDict asFLDict() {
        return FLDict.create(this.impl.nAsDict(this.peer));
    }

    public Map<String, Object> asDict() {
        return asFLDict().asDict();
    }

    public Object asObject() {
        switch (this.impl.nGetType(this.peer)) {
            case 1:
                return Boolean.valueOf(asBool());
            case 2:
                if (isInteger()) {
                    return isUnsigned() ? Long.valueOf(asUnsigned()) : Long.valueOf(asInt());
                }
                return isDouble() ? Double.valueOf(asDouble()) : Float.valueOf(asFloat());
            case 3:
                return asString();
            case 4:
                return asData();
            case 5:
                return asArray();
            case 6:
                return asDict();
            default:
                return null;
        }
    }

    <T> T withContent(Fn.NonNullFunction<Long, T> nonNullFunction) {
        return nonNullFunction.apply(Long.valueOf(this.peer));
    }

    FLArray asFLArray() {
        return FLArray.create(this.impl.nAsArray(this.peer));
    }
}

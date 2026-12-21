package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.internal.fleece.impl.NativeFLDict;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FLDict {
    private static final NativeImpl NATIVE_IMPL = new NativeFLDict();
    private final NativeImpl impl;
    private final long peer;

    public interface NativeImpl {
        long nCount(long j);

        void nFree(long j);

        long nGet(long j, byte[] bArr);

        long nGetCount(long j);

        String nGetKey(long j);

        long nGetValue(long j);

        long nInit(long j);

        boolean nNext(long j);
    }

    public static FLDict create(long j) {
        return new FLDict(NATIVE_IMPL, j);
    }

    FLDict(NativeImpl nativeImpl, long j) {
        this.impl = nativeImpl;
        this.peer = Preconditions.assertNotZero(j, "peer");
    }

    public FLValue toFLValue() {
        return FLValue.getFLValue(this.peer);
    }

    public long count() {
        return this.impl.nCount(this.peer);
    }

    public FLValue get(String str) {
        if (str == null) {
            return null;
        }
        long jNGet = this.impl.nGet(this.peer, str.getBytes(StandardCharsets.UTF_8));
        if (jNGet != 0) {
            return FLValue.getFLValue(jNGet);
        }
        return null;
    }

    public Map<String, Object> asDict() throws Exception {
        HashMap map = new HashMap();
        FLDictIterator it = iterator();
        while (true) {
            try {
                String key = it.getKey();
                if (key != null) {
                    map.put(key, it.getValue().asObject());
                    it.next();
                } else {
                    it.close();
                    return map;
                }
            } catch (Throwable th) {
                if (it != null) {
                    try {
                        it.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public FLDictIterator iterator() {
        return new FLDictIterator(this.impl, this);
    }

    <T> T withContent(Fn.Function<Long, T> function) {
        return function.apply(Long.valueOf(this.peer));
    }
}

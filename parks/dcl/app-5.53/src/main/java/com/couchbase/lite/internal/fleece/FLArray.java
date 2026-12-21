package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.internal.fleece.impl.NativeFLArray;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class FLArray {
    private static final NativeImpl NATIVE_IMPL = new NativeFLArray();
    private final NativeImpl impl;
    private final long peer;

    public interface NativeImpl {
        long nCount(long j);

        void nFree(long j);

        long nGet(long j, long j2);

        long nGetValue(long j);

        long nGetValueAt(long j, int i);

        long nInit(long j);

        boolean nNext(long j);
    }

    public static FLArray create(long j) {
        return new FLArray(NATIVE_IMPL, j);
    }

    public static FLArrayIterator unmanagedIterator(long j) {
        return new FLArrayIterator.UnmanagedFLArrayIterator(NATIVE_IMPL, j);
    }

    private FLArray(NativeImpl nativeImpl, long j) {
        Preconditions.assertNotZero(j, "peer");
        this.peer = j;
        this.impl = nativeImpl;
    }

    public long count() {
        return this.impl.nCount(this.peer);
    }

    public FLValue get(long j) {
        return FLValue.getFLValue(this.impl.nGet(this.peer, j));
    }

    public List<Object> asArray() {
        return asTypedArray();
    }

    public <T> List<T> asTypedArray() {
        ArrayList arrayList = new ArrayList();
        FLArrayIterator it = iterator();
        while (true) {
            try {
                FLValue value = it.getValue();
                if (value != null) {
                    arrayList.add(value.asObject());
                    it.next();
                } else {
                    it.close();
                    return arrayList;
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

    public FLArrayIterator iterator() {
        return new FLArrayIterator.ManagedFLArrayIterator(this.impl, this);
    }

    <T> T withContent(Fn.Function<Long, T> function) {
        return function.apply(Long.valueOf(this.peer));
    }
}

package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.internal.fleece.impl.NativeFLSliceResult;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public abstract class FLSliceResult implements AutoCloseable {
    private static final NativeImpl NATIVE_IMPL = new NativeFLSliceResult();
    final long base;
    private NativeImpl impl;
    final long size;

    public interface NativeImpl {
        byte[] nGetBuf(long j, long j2);

        void nRelease(long j, long j2);
    }

    protected abstract void release(NativeImpl nativeImpl);

    private static final class ManagedFLSliceResult extends FLSliceResult {
        ManagedFLSliceResult(NativeImpl nativeImpl, long j, long j2) {
            super(nativeImpl, j, j2);
        }

        @Override // com.couchbase.lite.internal.fleece.FLSliceResult
        protected void release(NativeImpl nativeImpl) {
            nativeImpl.nRelease(this.base, this.size);
        }

        protected void finalize() throws Throwable {
            try {
                close();
            } finally {
                super.finalize();
            }
        }
    }

    private static final class UnmanagedFLSliceResult extends FLSliceResult {
        @Override // com.couchbase.lite.internal.fleece.FLSliceResult
        protected void release(NativeImpl nativeImpl) {
        }

        UnmanagedFLSliceResult(NativeImpl nativeImpl, long j, long j2) {
            super(nativeImpl, j, j2);
        }
    }

    public static FLSliceResult createManagedSlice(long j, long j2) {
        return new ManagedFLSliceResult(NATIVE_IMPL, j, j2);
    }

    public static FLSliceResult createUnmanagedSlice(long j, long j2) {
        return new UnmanagedFLSliceResult(NATIVE_IMPL, j, j2);
    }

    public static FLSliceResult createTestSlice() {
        return createManagedSlice(0L, 0L);
    }

    private FLSliceResult(NativeImpl nativeImpl, long j, long j2) {
        this.impl = nativeImpl;
        this.base = j;
        this.size = Preconditions.assertNotNegative(j2, "size");
    }

    public String toString() {
        return "SliceResult{" + ClassUtils.objId(this) + " @0x0" + Long.toHexString(this.base) + ", " + this.size + "}";
    }

    public long getBase() {
        return this.base;
    }

    public long getSize() {
        return this.size;
    }

    public byte[] getContent() {
        byte[] bArrNGetBuf;
        synchronized (this) {
            try {
                NativeImpl nativeImpl = this.impl;
                if (nativeImpl == null) {
                    throw new IllegalStateException("Attempt to use a closed slice");
                }
                bArrNGetBuf = nativeImpl.nGetBuf(this.base, this.size);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrNGetBuf;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        NativeImpl nativeImpl;
        synchronized (this) {
            nativeImpl = this.impl;
            this.impl = null;
        }
        if (nativeImpl != null) {
            release(nativeImpl);
        }
    }
}

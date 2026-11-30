package com.couchbase.lite.internal.fleece;

import com.couchbase.lite.internal.fleece.impl.NativeFLSliceResult;
import com.couchbase.lite.internal.utils.ClassUtils;
import com.couchbase.lite.internal.utils.Preconditions;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class FLSliceResult implements AutoCloseable {
    private static final NativeImpl NATIVE_IMPL = new NativeFLSliceResult();
    final long base;
    private NativeImpl impl;
    final long size;

    private static final class ManagedFLSliceResult extends FLSliceResult {
        ManagedFLSliceResult(NativeImpl nativeImpl, long j, long j2) {
            super(nativeImpl, j, j2);
        }

        protected void finalize() throws Throwable {
            try {
                close();
            } finally {
                super.finalize();
            }
        }

        @Override // com.couchbase.lite.internal.fleece.FLSliceResult
        protected void release(NativeImpl nativeImpl) {
            nativeImpl.nRelease(this.base, this.size);
        }
    }

    public interface NativeImpl {
        byte[] nGetBuf(long j, long j2);

        void nRelease(long j, long j2);
    }

    private static final class UnmanagedFLSliceResult extends FLSliceResult {
        UnmanagedFLSliceResult(NativeImpl nativeImpl, long j, long j2) {
            super(nativeImpl, j, j2);
        }

        @Override // com.couchbase.lite.internal.fleece.FLSliceResult
        protected void release(NativeImpl nativeImpl) {
        }
    }

    public static FLSliceResult createManagedSlice(long j, long j2) {
        return new ManagedFLSliceResult(NATIVE_IMPL, j, j2);
    }

    public static FLSliceResult createTestSlice() {
        return createManagedSlice(0L, 0L);
    }

    public static FLSliceResult createUnmanagedSlice(long j, long j2) {
        return new UnmanagedFLSliceResult(NATIVE_IMPL, j, j2);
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

    public long getBase() {
        return this.base;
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

    public long getSize() {
        return this.size;
    }

    protected abstract void release(NativeImpl nativeImpl);

    public String toString() {
        return "SliceResult{" + ClassUtils.objId(this) + " @0x0" + Long.toHexString(this.base) + ", " + this.size + "}";
    }

    private FLSliceResult(NativeImpl nativeImpl, long j, long j2) {
        this.impl = nativeImpl;
        this.base = j;
        this.size = Preconditions.assertNotNegative(j2, "size");
    }
}

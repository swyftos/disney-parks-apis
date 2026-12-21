package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4IndexUpdater;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4IndexUpdater extends C4NativePeer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4IndexUpdater();
    private final int count;
    private final NativeImpl impl;

    public interface NativeImpl {
        void nClose(long j);

        void nFinish(long j) throws LiteCoreException;

        long nGetCount(long j);

        long nGetValueAt(long j, long j2);

        void nSetVectorAt(long j, long j2, float[] fArr) throws LiteCoreException;

        boolean nSkipVectorAt(long j, long j2);
    }

    public static C4IndexUpdater create(long j) {
        return new C4IndexUpdater(NATIVE_IMPL, j);
    }

    private C4IndexUpdater(NativeImpl nativeImpl, long j) {
        super(j);
        this.impl = nativeImpl;
        this.count = Preconditions.assertInt(nativeImpl.nGetCount(j), "count");
    }

    public int getCount() {
        return this.count;
    }

    public FLValue getValueAt(final int i) {
        return (FLValue) nullableWithPeerOrThrow(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4IndexUpdater$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return C4IndexUpdater.m459$r8$lambda$BfFyAtiQ6vVzcvl3aq3NOLHII(this.f$0, i, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$BfFyA-tiQ6v-Vzcvl3aq3NOLHII, reason: not valid java name */
    public static /* synthetic */ FLValue m459$r8$lambda$BfFyAtiQ6vVzcvl3aq3NOLHII(C4IndexUpdater c4IndexUpdater, int i, Long l) {
        long jNGetValueAt = c4IndexUpdater.impl.nGetValueAt(l.longValue(), i);
        if (jNGetValueAt == 0) {
            return null;
        }
        return FLValue.getFLValue(jNGetValueAt);
    }

    public void setVector(final long j, final float[] fArr) throws Exception {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4IndexUpdater$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nSetVectorAt(((Long) obj).longValue(), j, fArr);
            }
        });
    }

    public boolean skipVector(final long j) {
        return ((Boolean) nonNullWithPeerOrThrow(new Fn.NonNullFunction() { // from class: com.couchbase.lite.internal.core.C4IndexUpdater$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunction
            public final Object apply(Object obj) {
                return Boolean.valueOf(this.f$0.impl.nSkipVectorAt(((Long) obj).longValue(), j));
            }
        })).booleanValue();
    }

    public void finish() throws Exception {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4IndexUpdater$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                nativeImpl.nFinish(((Long) obj).longValue());
            }
        });
        close();
    }

    @Override // java.lang.AutoCloseable
    public void close() throws Exception {
        NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        releasePeer(null, new C4IndexUpdater$$ExternalSyntheticLambda3(nativeImpl));
    }

    protected void finalize() throws Throwable {
        try {
            LogDomain logDomain = LogDomain.DATABASE;
            NativeImpl nativeImpl = this.impl;
            Objects.requireNonNull(nativeImpl);
            releasePeer(logDomain, new C4IndexUpdater$$ExternalSyntheticLambda3(nativeImpl));
        } finally {
            super.finalize();
        }
    }
}

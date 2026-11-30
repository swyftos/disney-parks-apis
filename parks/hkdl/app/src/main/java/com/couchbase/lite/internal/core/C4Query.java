package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.QueryLanguage;
import com.couchbase.lite.internal.core.impl.NativeC4Query;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.utils.Fn;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4Query extends C4Peer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Query();
    private final NativeImpl impl;

    public interface NativeImpl {
        int nColumnCount(long j);

        String nColumnName(long j, int i);

        long nCreateQuery(long j, int i, String str) throws LiteCoreException;

        String nExplain(long j);

        void nFree(long j);

        long nRun(long j, long j2, long j3) throws LiteCoreException;

        void nSetParameters(long j, long j2, long j3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C4Query(final NativeImpl nativeImpl, long j) {
        super(j, new C4Peer.PeerCleaner() { // from class: com.couchbase.lite.internal.core.c3
            @Override // com.couchbase.lite.internal.core.C4Peer.PeerCleaner
            public final void dispose(long j2) {
                nativeImpl.nFree(j2);
            }
        });
        Objects.requireNonNull(nativeImpl);
        this.impl = nativeImpl;
    }

    public static /* synthetic */ C4Query b(NativeImpl nativeImpl, QueryLanguage queryLanguage, String str, Long l) {
        return new C4Query(nativeImpl, nativeImpl.nCreateQuery(l.longValue(), queryLanguage.getCode(), str));
    }

    public static C4Query create(C4Database c4Database, QueryLanguage queryLanguage, String str) throws LiteCoreException {
        return create(NATIVE_IMPL, c4Database, queryLanguage, str);
    }

    public String explain() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.w2
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nExplain(((Long) obj).longValue());
            }
        });
    }

    public int getColumnCount() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Integer) withPeerOrDefault(0, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.z2
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Integer.valueOf(nativeImpl.nColumnCount(((Long) obj).longValue()));
            }
        })).intValue();
    }

    public String getColumnNameForIndex(final int i) {
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.y2
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return this.a.impl.nColumnName(((Long) obj).longValue(), i);
            }
        });
    }

    public C4QueryEnumerator run(final FLSliceResult fLSliceResult) throws LiteCoreException {
        return (C4QueryEnumerator) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.x2
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                C4Query c4Query = this.a;
                FLSliceResult fLSliceResult2 = fLSliceResult;
                return C4QueryEnumerator.create(c4Query.impl.nRun(((Long) obj).longValue(), fLSliceResult2.getBase(), fLSliceResult2.getSize()));
            }
        });
    }

    public void setParameters(final FLSliceResult fLSliceResult) throws Exception {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.a3
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) {
                C4Query c4Query = this.a;
                FLSliceResult fLSliceResult2 = fLSliceResult;
                c4Query.impl.nSetParameters(((Long) obj).longValue(), fLSliceResult2.getBase(), fLSliceResult2.getSize());
            }
        });
    }

    public static C4Query create(final NativeImpl nativeImpl, C4Database c4Database, final QueryLanguage queryLanguage, final String str) throws LiteCoreException {
        return (C4Query) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.b3
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4Query.b(nativeImpl, queryLanguage, str, (Long) obj);
            }
        });
    }
}

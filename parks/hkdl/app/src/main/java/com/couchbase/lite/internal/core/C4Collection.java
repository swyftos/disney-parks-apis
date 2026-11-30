package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.impl.NativeC4Collection;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4Collection extends C4Peer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Collection();
    private final C4Database db;
    private final NativeImpl impl;
    private final String name;
    private final String scope;

    public interface NativeImpl {
        boolean nCollectionIsValid(long j);

        void nCreateArrayIndex(long j, String str, String str2, String str3) throws LiteCoreException;

        long nCreateCollection(long j, String str, String str2) throws LiteCoreException;

        void nCreateFullTextIndex(long j, String str, int i, String str2, String str3, boolean z, String str4) throws LiteCoreException;

        void nCreatePredictiveIndex(long j, String str, String str2) throws LiteCoreException;

        void nCreateValueIndex(long j, String str, int i, String str2, String str3) throws LiteCoreException;

        void nCreateVectorIndex(long j, String str, String str2, long j2, int i, long j3, int i2, long j4, long j5, long j6, long j7, long j8, boolean z) throws LiteCoreException;

        void nDeleteIndex(long j, String str) throws LiteCoreException;

        void nFree(long j);

        long nGetCollection(long j, String str, String str2) throws LiteCoreException;

        long nGetDefaultCollection(long j) throws LiteCoreException;

        long nGetDocExpiration(long j, String str) throws LiteCoreException;

        long nGetDocumentCount(long j);

        long nGetIndex(long j, String str) throws LiteCoreException;

        long nGetIndexesInfo(long j) throws LiteCoreException;

        void nPurgeDoc(long j, String str) throws LiteCoreException;

        void nSetDocExpiration(long j, String str, long j2) throws LiteCoreException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C4Collection(final NativeImpl nativeImpl, long j, C4Database c4Database, String str, String str2) {
        super(j, new C4Peer.PeerCleaner() { // from class: com.couchbase.lite.internal.core.j0
            @Override // com.couchbase.lite.internal.core.C4Peer.PeerCleaner
            public final void dispose(long j2) {
                nativeImpl.nFree(j2);
            }
        });
        Objects.requireNonNull(nativeImpl);
        this.impl = nativeImpl;
        this.db = c4Database;
        this.scope = str;
        this.name = str2;
    }

    public static C4Collection create(C4Database c4Database, String str, String str2) throws LiteCoreException {
        return create(NATIVE_IMPL, c4Database, str, str2);
    }

    public static C4Collection get(C4Database c4Database, String str, String str2) throws LiteCoreException {
        return get(NATIVE_IMPL, c4Database, str, str2);
    }

    public static C4Collection getDefault(C4Database c4Database) throws LiteCoreException {
        return getDefault(NATIVE_IMPL, c4Database);
    }

    public void createArrayIndex(final String str, final String str2, final String str3) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.t
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nCreateArrayIndex(((Long) obj).longValue(), str, str2, str3);
            }
        });
    }

    public C4CollectionObserver createCollectionObserver(final Runnable runnable) throws LiteCoreException {
        return (C4CollectionObserver) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.i0
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4CollectionObserver.newObserver(((Long) obj).longValue(), runnable);
            }
        });
    }

    public C4Document createDocument(String str, FLSliceResult fLSliceResult, int i) throws LiteCoreException {
        return C4Document.create(this, str, fLSliceResult, i);
    }

    public C4DocumentObserver createDocumentObserver(final String str, final Runnable runnable) throws LiteCoreException {
        return (C4DocumentObserver) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.z
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4CollectionDocObserver.newObserver(((Long) obj).longValue(), str, runnable);
            }
        });
    }

    public void createFullTextIndex(final String str, final int i, final String str2, final String str3, final boolean z, final String str4) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.f0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nCreateFullTextIndex(((Long) obj).longValue(), str, i, str2, str3, z, str4);
            }
        });
    }

    public void createPredictiveIndex(final String str, final String str2) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.u
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nCreatePredictiveIndex(((Long) obj).longValue(), str, str2);
            }
        });
    }

    public void createValueIndex(final String str, final int i, final String str2, final String str3) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.a0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nCreateValueIndex(((Long) obj).longValue(), str, i, str2, str3);
            }
        });
    }

    public void createVectorIndex(final String str, final String str2, final long j, final int i, final long j2, final int i2, final long j3, final long j4, final long j5, final long j6, final long j7, final boolean z) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.b0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nCreateVectorIndex(((Long) obj).longValue(), str, str2, j, i, j2, i2, j3, j4, j5, j6, j7, z);
            }
        });
    }

    public void deleteIndex(final String str) throws LiteCoreException {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.c0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nDeleteIndex(((Long) obj).longValue(), str);
            }
        });
    }

    public C4Database getDb() {
        return this.db;
    }

    public C4Document getDocument(String str) throws LiteCoreException {
        return C4Document.get(this, (String) Preconditions.assertNotNull(str, "doc ID"));
    }

    public long getDocumentCount() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.y
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetDocumentCount(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public long getDocumentExpiration(final String str) throws LiteCoreException {
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.h0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(this.a.impl.nGetDocExpiration(((Long) obj).longValue(), str));
            }
        })).longValue();
    }

    public C4Document getDocumentWithRevs(String str) throws LiteCoreException {
        return C4Document.getWithRevs(this, (String) Preconditions.assertNotNull(str, "doc ID"));
    }

    public C4Index getIndex(final String str) throws LiteCoreException {
        long jLongValue = ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.g0
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(this.a.impl.nGetIndex(((Long) obj).longValue(), str));
            }
        })).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return C4Index.create(jLongValue);
    }

    public FLValue getIndexesInfo() throws LiteCoreException {
        return (FLValue) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.w
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return FLValue.getFLValue(this.a.impl.nGetIndexesInfo(((Long) obj).longValue()));
            }
        });
    }

    public String getName() {
        return this.name;
    }

    public String getScope() {
        return this.scope;
    }

    public boolean isValid() {
        Boolean bool = Boolean.FALSE;
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Boolean) withPeerOrDefault(bool, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.v
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nCollectionIsValid(((Long) obj).longValue()));
            }
        })).booleanValue();
    }

    public void purgeDocument(final String str) throws LiteCoreException {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.d0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nPurgeDoc(((Long) obj).longValue(), str);
            }
        });
    }

    public void setDocumentExpiration(final String str, final long j) throws LiteCoreException {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.r
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.a.impl.nSetDocExpiration(((Long) obj).longValue(), str, j);
            }
        });
    }

    @Override // com.couchbase.lite.internal.core.C4Peer
    public String toString() {
        return "C4Collection" + super.toString();
    }

    static C4Collection create(final NativeImpl nativeImpl, C4Database c4Database, final String str, final String str2) throws LiteCoreException {
        return new C4Collection(nativeImpl, ((Long) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.e0
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nCreateCollection(((Long) obj).longValue(), str, str2));
            }
        })).longValue(), c4Database, str, str2);
    }

    static C4Collection get(final NativeImpl nativeImpl, C4Database c4Database, final String str, final String str2) throws LiteCoreException {
        long jLongValue = ((Long) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.s
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetCollection(((Long) obj).longValue(), str, str2));
            }
        })).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return new C4Collection(nativeImpl, jLongValue, c4Database, str, str2);
    }

    static C4Collection getDefault(final NativeImpl nativeImpl, C4Database c4Database) throws LiteCoreException {
        Objects.requireNonNull(nativeImpl);
        return new C4Collection(nativeImpl, ((Long) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.x
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetDefaultCollection(((Long) obj).longValue()));
            }
        })).longValue(), c4Database, "_default", "_default");
    }
}

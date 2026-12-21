package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.impl.NativeC4Collection;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.fleece.FLValue;
import com.couchbase.lite.internal.utils.Fn;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    public static C4Collection create(C4Database c4Database, String str, String str2) throws LiteCoreException {
        return create(NATIVE_IMPL, c4Database, str, str2);
    }

    public static C4Collection get(C4Database c4Database, String str, String str2) throws LiteCoreException {
        return get(NATIVE_IMPL, c4Database, str, str2);
    }

    public static C4Collection getDefault(C4Database c4Database) throws LiteCoreException {
        return getDefault(NATIVE_IMPL, c4Database);
    }

    static C4Collection create(final NativeImpl nativeImpl, C4Database c4Database, final String str, final String str2) throws LiteCoreException {
        return new C4Collection(nativeImpl, ((Long) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nCreateCollection(((Long) obj).longValue(), str, str2));
            }
        })).longValue(), c4Database, str, str2);
    }

    static C4Collection get(final NativeImpl nativeImpl, C4Database c4Database, final String str, final String str2) throws LiteCoreException {
        long jLongValue = ((Long) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda10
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
        return new C4Collection(nativeImpl, ((Long) c4Database.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda15
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetDefaultCollection(((Long) obj).longValue()));
            }
        })).longValue(), c4Database, "_default", "_default");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C4Collection(final NativeImpl nativeImpl, long j, C4Database c4Database, String str, String str2) {
        super(j, new C4Peer.PeerCleaner() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda9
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

    @Override // com.couchbase.lite.internal.core.C4Peer
    public String toString() {
        return "C4Collection" + super.toString();
    }

    public boolean isValid() {
        Boolean bool = Boolean.FALSE;
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Boolean) withPeerOrDefault(bool, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda13
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Boolean.valueOf(nativeImpl.nCollectionIsValid(((Long) obj).longValue()));
            }
        })).booleanValue();
    }

    public long getDocumentCount() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda16
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetDocumentCount(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public C4Document getDocument(String str) throws LiteCoreException {
        return C4Document.get(this, (String) Preconditions.assertNotNull(str, "doc ID"));
    }

    public C4Document getDocumentWithRevs(String str) throws LiteCoreException {
        return C4Document.getWithRevs(this, (String) Preconditions.assertNotNull(str, "doc ID"));
    }

    public C4Document createDocument(String str, FLSliceResult fLSliceResult, int i) throws LiteCoreException {
        return C4Document.create(this, str, fLSliceResult, i);
    }

    public void setDocumentExpiration(final String str, final long j) throws LiteCoreException {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nSetDocExpiration(((Long) obj).longValue(), str, j);
            }
        });
    }

    public long getDocumentExpiration(final String str) throws LiteCoreException {
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda7
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(this.f$0.impl.nGetDocExpiration(((Long) obj).longValue(), str));
            }
        })).longValue();
    }

    public void purgeDocument(final String str) throws LiteCoreException {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nPurgeDoc(((Long) obj).longValue(), str);
            }
        });
    }

    public C4CollectionObserver createCollectionObserver(final Runnable runnable) throws LiteCoreException {
        return (C4CollectionObserver) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda8
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4CollectionObserver.newObserver(((Long) obj).longValue(), runnable);
            }
        });
    }

    public C4DocumentObserver createDocumentObserver(final String str, final Runnable runnable) throws LiteCoreException {
        return (C4DocumentObserver) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda17
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4CollectionDocObserver.newObserver(((Long) obj).longValue(), str, runnable);
            }
        });
    }

    public void createValueIndex(final String str, final int i, final String str2, final String str3) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda18
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nCreateValueIndex(((Long) obj).longValue(), str, i, str2, str3);
            }
        });
    }

    public void createArrayIndex(final String str, final String str2, final String str3) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda11
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nCreateArrayIndex(((Long) obj).longValue(), str, str2, str3);
            }
        });
    }

    public void createFullTextIndex(final String str, final int i, final String str2, final String str3, final boolean z, final String str4) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nCreateFullTextIndex(((Long) obj).longValue(), str, i, str2, str3, z, str4);
            }
        });
    }

    public void createPredictiveIndex(final String str, final String str2) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda12
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nCreatePredictiveIndex(((Long) obj).longValue(), str, str2);
            }
        });
    }

    public void createVectorIndex(final String str, final String str2, final long j, final int i, final long j2, final int i2, final long j3, final long j4, final long j5, final long j6, final long j7, final boolean z) throws Exception {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nCreateVectorIndex(((Long) obj).longValue(), str, str2, j, i, j2, i2, j3, j4, j5, j6, j7, z);
            }
        });
    }

    public FLValue getIndexesInfo() throws LiteCoreException {
        return (FLValue) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda14
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return FLValue.getFLValue(this.f$0.impl.nGetIndexesInfo(((Long) obj).longValue()));
            }
        });
    }

    public C4Index getIndex(final String str) throws LiteCoreException {
        long jLongValue = ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(this.f$0.impl.nGetIndex(((Long) obj).longValue(), str));
            }
        })).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return C4Index.create(jLongValue);
    }

    public void deleteIndex(final String str) throws LiteCoreException {
        voidWithPeerOrWarn(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Collection$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nDeleteIndex(((Long) obj).longValue(), str);
            }
        });
    }

    public C4Database getDb() {
        return this.db;
    }

    public String getScope() {
        return this.scope;
    }

    public String getName() {
        return this.name;
    }
}

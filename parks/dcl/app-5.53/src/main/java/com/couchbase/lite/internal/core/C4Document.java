package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.core.impl.NativeC4Document;
import com.couchbase.lite.internal.fleece.FLDict;
import com.couchbase.lite.internal.fleece.FLSharedKeys;
import com.couchbase.lite.internal.fleece.FLSliceResult;
import com.couchbase.lite.internal.logging.Log;
import com.couchbase.lite.internal.utils.Fn;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4Document extends C4Peer {
    private static final NativeImpl NATIVE_IMPL = new NativeC4Document();
    private final NativeImpl impl;

    public interface NativeImpl {
        String nBodyAsJSON(long j, boolean z) throws LiteCoreException;

        long nCreateFromSlice(long j, String str, long j2, long j3, int i) throws LiteCoreException;

        boolean nDictContainsBlobs(long j, long j2, long j3);

        void nFree(long j);

        int nGetFlags(long j);

        long nGetFromCollection(long j, String str, boolean z, boolean z2) throws LiteCoreException;

        String nGetRevID(long j);

        String nGetRevisionHistory(long j, long j2, long j3, String[] strArr) throws LiteCoreException;

        long nGetSelectedBody2(long j);

        int nGetSelectedFlags(long j);

        String nGetSelectedRevID(long j);

        long nGetSelectedSequence(long j);

        long nGetSequence(long j);

        long nGetTimestamp(long j);

        void nResolveConflict(long j, String str, String str2, byte[] bArr, int i) throws LiteCoreException;

        void nSave(long j, int i) throws LiteCoreException;

        void nSelectNextLeafRevision(long j, boolean z, boolean z2) throws LiteCoreException;

        long nUpdate(long j, long j2, long j3, int i) throws LiteCoreException;
    }

    public static /* synthetic */ C4Document $r8$lambda$xdNkdi7CWfffopmZJ8fzT3_8C90(String str, FLSliceResult fLSliceResult, int i, Long l) {
        NativeImpl nativeImpl = NATIVE_IMPL;
        return new C4Document(nativeImpl, nativeImpl.nCreateFromSlice(l.longValue(), str, fLSliceResult == null ? 0L : fLSliceResult.getBase(), fLSliceResult != null ? fLSliceResult.getSize() : 0L, i));
    }

    static C4Document create(C4Collection c4Collection, final String str, final FLSliceResult fLSliceResult, final int i) throws LiteCoreException {
        return (C4Document) c4Collection.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda19
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return C4Document.$r8$lambda$xdNkdi7CWfffopmZJ8fzT3_8C90(str, fLSliceResult, i, (Long) obj);
            }
        });
    }

    static C4Document get(C4Collection c4Collection, final String str) throws LiteCoreException {
        long jLongValue = ((Long) c4Collection.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda1
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(C4Document.NATIVE_IMPL.nGetFromCollection(((Long) obj).longValue(), str, true, false));
            }
        })).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return new C4Document(NATIVE_IMPL, jLongValue);
    }

    static C4Document getWithRevs(C4Collection c4Collection, final String str) throws LiteCoreException {
        long jLongValue = ((Long) c4Collection.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda2
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(C4Document.NATIVE_IMPL.nGetFromCollection(((Long) obj).longValue(), str, true, true));
            }
        })).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return new C4Document(NATIVE_IMPL, jLongValue);
    }

    static C4Document getOrCreateDocument(C4Collection c4Collection, final String str) throws LiteCoreException {
        long jLongValue = ((Long) c4Collection.withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda13
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(C4Document.NATIVE_IMPL.nGetFromCollection(((Long) obj).longValue(), str, false, true));
            }
        })).longValue();
        if (jLongValue == 0) {
            throw new LiteCoreException(1, 7, "Could not create document: " + str);
        }
        return new C4Document(NATIVE_IMPL, jLongValue);
    }

    public static boolean dictContainsBlobs(FLSliceResult fLSliceResult, FLSharedKeys fLSharedKeys) {
        return NATIVE_IMPL.nDictContainsBlobs(fLSliceResult.getBase(), fLSliceResult.getSize(), fLSharedKeys.getHandle());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C4Document(final NativeImpl nativeImpl, long j) {
        super(j, new C4Peer.PeerCleaner() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda7
            @Override // com.couchbase.lite.internal.core.C4Peer.PeerCleaner
            public final void dispose(long j2) {
                nativeImpl.nFree(j2);
            }
        }, true);
        Objects.requireNonNull(nativeImpl);
        this.impl = nativeImpl;
    }

    C4Document(long j) {
        this(NATIVE_IMPL, j);
    }

    public String getRevID() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda3
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetRevID(((Long) obj).longValue());
            }
        });
    }

    public long getSequence() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda17
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetSequence(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public int getSelectedFlags() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Integer) withPeerOrDefault(0, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda5
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Integer.valueOf(nativeImpl.nGetSelectedFlags(((Long) obj).longValue()));
            }
        })).intValue();
    }

    public String getSelectedRevID() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda12
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return nativeImpl.nGetSelectedRevID(((Long) obj).longValue());
            }
        });
    }

    public String getRevisionHistory(C4Collection c4Collection, final long j, List<String> list) throws LiteCoreException {
        final String[] strArr = list == null ? null : (String[]) list.toArray(new String[0]);
        return (String) c4Collection.withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda14
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return C4Document.m456$r8$lambda$7Izd5eGWQwweaviSZtxik2BpRs(this.f$0, j, strArr, (Long) obj);
            }
        });
    }

    /* JADX INFO: renamed from: $r8$lambda$7Izd5eGWQw-weaviSZtxik2BpRs, reason: not valid java name */
    public static /* synthetic */ String m456$r8$lambda$7Izd5eGWQwweaviSZtxik2BpRs(final C4Document c4Document, final long j, final String[] strArr, final Long l) {
        c4Document.getClass();
        return (String) c4Document.withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda10
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nGetRevisionHistory(l.longValue(), ((Long) obj).longValue(), j, strArr);
            }
        });
    }

    public long getSelectedSequence() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda8
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetSelectedSequence(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public FLDict getSelectedBody2() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        long jLongValue = ((Long) withPeerOrThrow(new Fn.NonNullFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda6
            @Override // com.couchbase.lite.internal.utils.Fn.NonNullFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetSelectedBody2(((Long) obj).longValue()));
            }
        })).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return FLDict.create(jLongValue);
    }

    public long getTimestamp() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Long) withPeerOrDefault(-1L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda4
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Long.valueOf(nativeImpl.nGetTimestamp(((Long) obj).longValue()));
            }
        })).longValue();
    }

    public void selectNextLeafRevision(final boolean z, final boolean z2) throws Exception {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda18
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nSelectNextLeafRevision(((Long) obj).longValue(), z, z2);
            }
        });
    }

    public void resolveConflict(final String str, final String str2, final byte[] bArr, final int i) throws LiteCoreException {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda16
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nResolveConflict(((Long) obj).longValue(), str, str2, bArr, i);
            }
        });
    }

    public C4Document update(final FLSliceResult fLSliceResult, final int i) throws LiteCoreException {
        long jLongValue = ((Long) withPeerOrDefault(0L, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda0
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                C4Document c4Document = this.f$0;
                FLSliceResult fLSliceResult2 = fLSliceResult;
                return Long.valueOf(c4Document.impl.nUpdate(((Long) obj).longValue(), fLSliceResult2 == null ? 0L : fLSliceResult2.getBase(), fLSliceResult2 != null ? fLSliceResult2.getSize() : 0L, i));
            }
        })).longValue();
        if (jLongValue == 0) {
            return null;
        }
        return new C4Document(this.impl, jLongValue);
    }

    public void save(final int i) throws LiteCoreException {
        voidWithPeerOrThrow(new Fn.ConsumerThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda11
            @Override // com.couchbase.lite.internal.utils.Fn.ConsumerThrows
            public final void accept(Object obj) throws LiteCoreException {
                this.f$0.impl.nSave(((Long) obj).longValue(), i);
            }
        });
    }

    public String bodyAsJSON(final boolean z) throws LiteCoreException {
        return (String) withPeerOrNull(new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda15
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return this.f$0.impl.nBodyAsJSON(((Long) obj).longValue(), z);
            }
        });
    }

    public boolean docExists() {
        return C4Constants.hasFlags(getFlags(), C4Constants.DocumentFlags.EXISTS);
    }

    public boolean isDocDeleted() {
        return C4Constants.hasFlags(getFlags(), 1);
    }

    public boolean isDocConflicted() {
        return C4Constants.hasFlags(getFlags(), 2);
    }

    public boolean hasDocAttachments() {
        return C4Constants.hasFlags(getFlags(), 4);
    }

    public boolean isRevDeleted() {
        return C4Constants.hasFlags(getSelectedFlags(), 1);
    }

    public boolean isRevConflicted() {
        return C4Constants.hasFlags(getSelectedFlags(), 32);
    }

    public boolean hasRevAttachments() {
        return C4Constants.hasFlags(getFlags(), 8);
    }

    @Override // com.couchbase.lite.internal.core.C4Peer, java.lang.AutoCloseable
    public void close() {
        Log.w(LogDomain.DATABASE, "Unsafe call to C4Document.close()", new Exception("Unsafe call at:"));
    }

    @Override // com.couchbase.lite.internal.core.C4Peer
    public String toString() {
        return "C4Document" + super.toString();
    }

    private int getFlags() {
        final NativeImpl nativeImpl = this.impl;
        Objects.requireNonNull(nativeImpl);
        return ((Integer) withPeerOrDefault(0, new Fn.NullableFunctionThrows() { // from class: com.couchbase.lite.internal.core.C4Document$$ExternalSyntheticLambda9
            @Override // com.couchbase.lite.internal.utils.Fn.NullableFunctionThrows
            public final Object apply(Object obj) {
                return Integer.valueOf(nativeImpl.nGetFlags(((Long) obj).longValue()));
            }
        })).intValue();
    }
}

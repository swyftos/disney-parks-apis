package com.couchbase.lite.internal.core;

import com.couchbase.lite.LiteCoreException;
import com.couchbase.lite.internal.core.peers.TaggedWeakPeerBinding;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class C4CollectionDocObserver extends C4DocumentObserver {
    private C4CollectionDocObserver(C4DocumentObserver.NativeImpl nativeImpl, long j, long j2, Runnable runnable) {
        super(nativeImpl, j, j2, runnable);
    }

    public static C4CollectionDocObserver newObserver(long j, String str, Runnable runnable) throws LiteCoreException {
        return newObserver(C4DocumentObserver.NATIVE_IMPL, j, str, runnable);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static C4CollectionDocObserver newObserver(C4DocumentObserver.NativeImpl nativeImpl, long j, String str, Runnable runnable) throws LiteCoreException {
        TaggedWeakPeerBinding<C4DocumentObserver> taggedWeakPeerBinding = C4DocumentObserver.BOUND_OBSERVERS;
        long jReserveKey = taggedWeakPeerBinding.reserveKey();
        C4CollectionDocObserver c4CollectionDocObserver = new C4CollectionDocObserver(nativeImpl, jReserveKey, nativeImpl.nCreate(jReserveKey, j, str), runnable);
        taggedWeakPeerBinding.bind(jReserveKey, c4CollectionDocObserver);
        return c4CollectionDocObserver;
    }
}

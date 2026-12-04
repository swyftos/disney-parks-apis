package io.realm.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class OsSet implements h, k {
    private static final long e = nativeGetFinalizerPtr();
    private final long a;
    private final g b;
    private final OsSharedRealm c;
    private final Table d;

    public OsSet(UncheckedRow uncheckedRow, long j) {
        OsSharedRealm osSharedRealmT = uncheckedRow.b().t();
        this.c = osSharedRealmT;
        long[] jArrNativeCreate = nativeCreate(osSharedRealmT.getNativePtr(), uncheckedRow.getNativePtr(), j);
        this.a = jArrNativeCreate[0];
        g gVar = osSharedRealmT.context;
        this.b = gVar;
        gVar.a(this);
        if (jArrNativeCreate[1] != 0) {
            this.d = new Table(osSharedRealmT, jArrNativeCreate[1]);
        } else {
            this.d = null;
        }
    }

    private static native long[] nativeCreate(long j, long j2, long j3);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeSize(long j);

    public long a() {
        return nativeSize(this.a);
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return e;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.a;
    }
}

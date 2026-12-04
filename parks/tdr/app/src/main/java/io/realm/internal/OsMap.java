package io.realm.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class OsMap implements h {
    private static final long d = nativeGetFinalizerPtr();
    private final long a;
    private final g b;
    private final Table c;

    public OsMap(UncheckedRow uncheckedRow, long j) {
        OsSharedRealm osSharedRealmT = uncheckedRow.b().t();
        long[] jArrNativeCreate = nativeCreate(osSharedRealmT.getNativePtr(), uncheckedRow.getNativePtr(), j);
        this.a = jArrNativeCreate[0];
        if (jArrNativeCreate[1] != -1) {
            this.c = new Table(osSharedRealmT, jArrNativeCreate[1]);
        } else {
            this.c = null;
        }
        g gVar = osSharedRealmT.context;
        this.b = gVar;
        gVar.a(this);
    }

    private static native long[] nativeCreate(long j, long j2, long j3);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeSize(long j);

    public long a() {
        return nativeSize(this.a);
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return d;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.a;
    }
}

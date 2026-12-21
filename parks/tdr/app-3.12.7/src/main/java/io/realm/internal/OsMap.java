package io.realm.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsMap implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f34723d = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f34725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Table f34726c;

    public OsMap(UncheckedRow uncheckedRow, long j10) {
        OsSharedRealm osSharedRealmT = uncheckedRow.b().t();
        long[] jArrNativeCreate = nativeCreate(osSharedRealmT.getNativePtr(), uncheckedRow.getNativePtr(), j10);
        this.f34724a = jArrNativeCreate[0];
        if (jArrNativeCreate[1] != -1) {
            this.f34726c = new Table(osSharedRealmT, jArrNativeCreate[1]);
        } else {
            this.f34726c = null;
        }
        g gVar = osSharedRealmT.context;
        this.f34725b = gVar;
        gVar.a(this);
    }

    private static native long[] nativeCreate(long j10, long j11, long j12);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeSize(long j10);

    public long a() {
        return nativeSize(this.f34724a);
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34723d;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34724a;
    }
}

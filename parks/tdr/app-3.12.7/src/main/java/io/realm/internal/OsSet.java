package io.realm.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsSet implements h, k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f34787e = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f34789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final OsSharedRealm f34790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Table f34791d;

    public OsSet(UncheckedRow uncheckedRow, long j10) {
        OsSharedRealm osSharedRealmT = uncheckedRow.b().t();
        this.f34790c = osSharedRealmT;
        long[] jArrNativeCreate = nativeCreate(osSharedRealmT.getNativePtr(), uncheckedRow.getNativePtr(), j10);
        this.f34788a = jArrNativeCreate[0];
        g gVar = osSharedRealmT.context;
        this.f34789b = gVar;
        gVar.a(this);
        if (jArrNativeCreate[1] != 0) {
            this.f34791d = new Table(osSharedRealmT, jArrNativeCreate[1]);
        } else {
            this.f34791d = null;
        }
    }

    private static native long[] nativeCreate(long j10, long j11, long j12);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeSize(long j10);

    public long a() {
        return nativeSize(this.f34788a);
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34787e;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34788a;
    }
}

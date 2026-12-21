package io.realm.internal;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsSchemaInfo implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f34784c = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f34785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final OsSharedRealm f34786b;

    public OsSchemaInfo(Collection<OsObjectSchemaInfo> collection) {
        this.f34785a = nativeCreateFromList(a(collection));
        g.f34835c.a(this);
        this.f34786b = null;
    }

    private static long[] a(Collection<OsObjectSchemaInfo> collection) {
        long[] jArr = new long[collection.size()];
        Iterator<OsObjectSchemaInfo> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            jArr[i10] = it.next().getNativePtr();
            i10++;
        }
        return jArr;
    }

    private static native long nativeCreateFromList(long[] jArr);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeGetObjectSchemaInfo(long j10, String str);

    public OsObjectSchemaInfo b(String str) {
        return new OsObjectSchemaInfo(nativeGetObjectSchemaInfo(this.f34785a, str));
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34784c;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34785a;
    }

    OsSchemaInfo(long j10, OsSharedRealm osSharedRealm) {
        this.f34785a = j10;
        this.f34786b = osSharedRealm;
    }
}

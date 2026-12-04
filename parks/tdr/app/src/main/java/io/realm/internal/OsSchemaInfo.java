package io.realm.internal;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class OsSchemaInfo implements h {
    private static final long c = nativeGetFinalizerPtr();
    private long a;
    private final OsSharedRealm b;

    public OsSchemaInfo(Collection<OsObjectSchemaInfo> collection) {
        this.a = nativeCreateFromList(a(collection));
        g.c.a(this);
        this.b = null;
    }

    private static long[] a(Collection<OsObjectSchemaInfo> collection) {
        long[] jArr = new long[collection.size()];
        Iterator<OsObjectSchemaInfo> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = it.next().getNativePtr();
            i++;
        }
        return jArr;
    }

    private static native long nativeCreateFromList(long[] jArr);

    private static native long nativeGetFinalizerPtr();

    private static native long nativeGetObjectSchemaInfo(long j, String str);

    public OsObjectSchemaInfo b(String str) {
        return new OsObjectSchemaInfo(nativeGetObjectSchemaInfo(this.a, str));
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return c;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.a;
    }

    OsSchemaInfo(long j, OsSharedRealm osSharedRealm) {
        this.a = j;
        this.b = osSharedRealm;
    }
}

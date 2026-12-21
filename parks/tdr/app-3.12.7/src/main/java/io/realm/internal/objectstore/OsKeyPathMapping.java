package io.realm.internal.objectstore;

import io.realm.internal.g;
import io.realm.internal.h;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsKeyPathMapping implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f34854b = nativeGetFinalizerMethodPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f34855a;

    public OsKeyPathMapping(long j10) {
        this.f34855a = -1L;
        this.f34855a = nativeCreateMapping(j10);
        g.f34835c.a(this);
    }

    private static native long nativeCreateMapping(long j10);

    private static native long nativeGetFinalizerMethodPtr();

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34854b;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34855a;
    }
}

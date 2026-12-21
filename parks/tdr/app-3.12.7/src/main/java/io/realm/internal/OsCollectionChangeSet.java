package io.realm.internal;

import io.realm.F;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class OsCollectionChangeSet implements F, h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f34715c = nativeGetFinalizerPtr();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f34717b;

    public OsCollectionChangeSet(long j10, boolean z10) {
        this.f34716a = j10;
        this.f34717b = z10;
        g.f34835c.a(this);
    }

    private F.a[] g(int[] iArr) {
        if (iArr == null) {
            return new F.a[0];
        }
        int length = iArr.length / 2;
        F.a[] aVarArr = new F.a[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            aVarArr[i10] = new F.a(iArr[i11], iArr[i11 + 1]);
        }
        return aVarArr;
    }

    private static native long nativeGetFinalizerPtr();

    private static native int[] nativeGetRanges(long j10, int i10);

    public F.a[] a() {
        return g(nativeGetRanges(this.f34716a, 2));
    }

    public F.a[] b() {
        return g(nativeGetRanges(this.f34716a, 0));
    }

    public Throwable c() {
        return null;
    }

    public F.a[] d() {
        return g(nativeGetRanges(this.f34716a, 1));
    }

    public boolean e() {
        return this.f34716a == 0;
    }

    public boolean f() {
        return this.f34717b;
    }

    @Override // io.realm.internal.h
    public long getNativeFinalizerPtr() {
        return f34715c;
    }

    @Override // io.realm.internal.h
    public long getNativePtr() {
        return this.f34716a;
    }

    public String toString() {
        if (this.f34716a == 0) {
            return "Change set is empty.";
        }
        return "Deletion Ranges: " + Arrays.toString(b()) + "\nInsertion Ranges: " + Arrays.toString(d()) + "\nChange Ranges: " + Arrays.toString(a());
    }
}

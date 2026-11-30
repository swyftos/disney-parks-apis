package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class fi3 extends a34 {
    public static a34 g(int i) {
        if (i < 0) {
            return a34.b;
        }
        return i > 0 ? a34.c : a34.a;
    }

    @Override // com.snap.camerakit.internal.a34
    public final int a() {
        return 0;
    }

    @Override // com.snap.camerakit.internal.a34
    public final a34 b(int i, int i2) {
        int i3;
        if (i < i2) {
            i3 = -1;
        } else {
            i3 = i > i2 ? 1 : 0;
        }
        return g(i3);
    }

    @Override // com.snap.camerakit.internal.a34
    public final a34 c(long j, long j2) {
        int i;
        if (j < j2) {
            i = -1;
        } else {
            i = j > j2 ? 1 : 0;
        }
        return g(i);
    }

    @Override // com.snap.camerakit.internal.a34
    public final a34 d(Object obj, Object obj2, aq2 aq2Var) {
        return g(aq2Var.compare(obj, obj2));
    }

    @Override // com.snap.camerakit.internal.a34
    public final a34 e(boolean z, boolean z2) {
        return g(z31.a(z, z2));
    }

    @Override // com.snap.camerakit.internal.a34
    public final a34 f(boolean z, boolean z2) {
        return g(z31.a(z2, z));
    }
}

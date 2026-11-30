package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class gx0 extends db2 {
    public final long c;
    public final boolean d;

    public gx0(long j, boolean z) {
        super(j, z);
        this.c = j;
        this.d = z;
        if (j < 0 || j > 1000) {
            throw new IllegalArgumentException(("Unexpected importance of [" + j + "], it should be in between 0 and 1000").toString());
        }
    }

    @Override // com.snap.camerakit.internal.db2
    public final long c() {
        return this.c;
    }

    @Override // com.snap.camerakit.internal.db2
    public final boolean d() {
        return this.d;
    }
}

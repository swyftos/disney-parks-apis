package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class j44 implements lg4 {
    public final int a;

    public j44(int i) {
        this.a = i;
    }

    @Override // com.snap.camerakit.internal.lg4
    public final int a() {
        return this.a;
    }

    @Override // com.snap.camerakit.internal.lg4
    public final int b() {
        return this.a > 0 ? 0 : -1;
    }

    @Override // com.snap.camerakit.internal.lg4
    public final int c(int i) {
        int i2 = i + 1;
        if (i2 < this.a) {
            return i2;
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.lg4
    public final int d(int i) {
        int i2 = i - 1;
        if (i2 >= 0) {
            return i2;
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.lg4
    public final lg4 a(int i) {
        return new j44(this.a + i);
    }

    @Override // com.snap.camerakit.internal.lg4
    public final lg4 b(int i) {
        return new j44(this.a - i);
    }

    @Override // com.snap.camerakit.internal.lg4
    public final int c() {
        int i = this.a;
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    @Override // com.snap.camerakit.internal.lg4
    public final lg4 d() {
        return new j44(0);
    }
}

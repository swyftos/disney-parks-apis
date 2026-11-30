package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes31.dex */
public final class xt3 implements g03 {
    public final g03 a;
    public final /* synthetic */ ah4 b;

    public xt3(ah4 ah4Var, s5 s5Var) {
        this.b = ah4Var;
        this.a = s5Var;
    }

    @Override // com.snap.camerakit.internal.g03
    public final void C(boolean z, int i, ArrayList arrayList) {
        this.a.C(z, i, arrayList);
    }

    @Override // com.snap.camerakit.internal.g03
    public final void J0(aw2 aw2Var, byte[] bArr) {
        this.a.J0(aw2Var, bArr);
    }

    @Override // com.snap.camerakit.internal.g03
    public final void K0(boolean z, int i, ox3 ox3Var, int i2) {
        this.a.K0(z, i, ox3Var, i2);
    }

    @Override // com.snap.camerakit.internal.g03
    public final void S1(int i, aw2 aw2Var) {
        this.b.l++;
        this.a.S1(i, aw2Var);
    }

    @Override // com.snap.camerakit.internal.g03
    public final void Y(v0 v0Var) {
        this.b.l++;
        this.a.Y(v0Var);
    }

    @Override // com.snap.camerakit.internal.g03
    public final void Y0(int i, int i2, boolean z) {
        if (z) {
            this.b.l++;
        }
        this.a.Y0(i, i2, z);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // com.snap.camerakit.internal.g03
    public final void d(int i, long j) {
        this.a.d(i, j);
    }

    @Override // com.snap.camerakit.internal.g03
    public final void e1(v0 v0Var) {
        this.a.e1(v0Var);
    }

    @Override // com.snap.camerakit.internal.g03
    public final void flush() {
        this.a.flush();
    }

    @Override // com.snap.camerakit.internal.g03
    public final int g() {
        return this.a.g();
    }

    @Override // com.snap.camerakit.internal.g03
    public final void j() {
        this.a.j();
    }
}

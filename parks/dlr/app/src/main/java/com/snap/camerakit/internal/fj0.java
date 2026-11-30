package com.snap.camerakit.internal;

import android.content.res.AssetFileDescriptor;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fj0 implements gh {
    public final /* synthetic */ gh a;

    public fj0(gh ghVar) {
        vc0.j(ghVar, "opener");
        this.a = ghVar;
    }

    @Override // com.snap.camerakit.internal.gh
    public final List a(String str) {
        return this.a.a(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final InputStream b(String str) {
        vc0.j(str, "uri");
        return this.a.b(str);
    }

    public abstract void b();

    @Override // com.snap.camerakit.internal.gh
    public final g7 c(String str) {
        vc0.j(str, "uri");
        return this.a.c(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean d(String str) {
        vc0.j(str, "uri");
        return this.a.d(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final u06 e(String str) {
        return this.a.e(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final String f(String str) {
        vc0.j(str, "uri");
        return this.a.f(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final AssetFileDescriptor g(String str) {
        return this.a.g(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean h(String str) {
        vc0.j(str, "uri");
        return this.a.h(str);
    }

    @Override // com.snap.camerakit.internal.gh
    public final int j() {
        return this.a.j();
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.o();
    }
}

package com.snap.camerakit.internal;

import android.content.res.AssetFileDescriptor;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ka6 implements gh, gc0 {
    public static final ka6 b = new ka6();
    public final /* synthetic */ m16 a = m16.INSTANCE;

    @Override // com.snap.camerakit.internal.gh
    public final List a(String str) {
        throw new UnsupportedOperationException("Noop ResourceOpener");
    }

    @Override // com.snap.camerakit.internal.gh
    public final InputStream b(String str) {
        vc0.j(str, "uri");
        throw new UnsupportedOperationException("Noop ResourceOpener");
    }

    @Override // com.snap.camerakit.internal.gc0
    public final void c() {
        this.a.getClass();
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean d(String str) {
        vc0.j(str, "uri");
        return false;
    }

    @Override // com.snap.camerakit.internal.gh
    public final u06 e(String str) {
        throw new UnsupportedOperationException("Noop ResourceOpener");
    }

    @Override // com.snap.camerakit.internal.gh
    public final String f(String str) {
        vc0.j(str, "uri");
        throw new UnsupportedOperationException("Noop ResourceOpener");
    }

    @Override // com.snap.camerakit.internal.gh
    public final AssetFileDescriptor g(String str) {
        throw new UnsupportedOperationException("Noop ResourceOpener");
    }

    @Override // com.snap.camerakit.internal.gh
    public final boolean h(String str) {
        vc0.j(str, "uri");
        return false;
    }

    @Override // com.snap.camerakit.internal.gh
    public final int j() {
        throw new UnsupportedOperationException("Noop ResourceOpener");
    }

    @Override // com.snap.camerakit.internal.gc0
    public final boolean o() {
        return this.a.o();
    }

    @Override // com.snap.camerakit.internal.gh
    public final g7 c(String str) {
        vc0.j(str, "uri");
        throw new UnsupportedOperationException("Noop ResourceOpener");
    }
}

package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SingleCloseImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class s extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f16992d;

    s(n nVar) {
        super(nVar);
        this.f16992d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        if (this.f16992d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}

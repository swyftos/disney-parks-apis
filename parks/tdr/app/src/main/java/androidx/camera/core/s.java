package androidx.camera.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SingleCloseImageProxy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class s extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f7640d;

    s(n nVar) {
        super(nVar);
        this.f7640d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.e, androidx.camera.core.n, java.lang.AutoCloseable
    public void close() {
        if (this.f7640d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}

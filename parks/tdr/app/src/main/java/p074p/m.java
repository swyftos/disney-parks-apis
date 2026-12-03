package p074p;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompatApi26Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class m extends l {
    m(Object obj) {
        super(obj);
    }

    @Override // p074p.p, p.k.a
    public void c(Surface surface) {
        ((OutputConfiguration) h()).addSurface(surface);
    }

    @Override // p074p.p, p.k.a
    public void f() {
        ((OutputConfiguration) h()).enableSurfaceSharing();
    }

    @Override // p074p.l, p074p.p, p.k.a
    public Object h() {
        throw null;
    }

    @Override // p074p.p
    final boolean i() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }
}

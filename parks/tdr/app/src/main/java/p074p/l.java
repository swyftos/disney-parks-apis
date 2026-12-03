package p074p;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: OutputConfigurationCompatApi24Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class l extends p {
    l(Object obj) {
        super(obj);
    }

    @Override // p074p.p, p.k.a
    public Surface a() {
        return ((OutputConfiguration) h()).getSurface();
    }

    @Override // p074p.p, p.k.a
    public Object h() {
        throw null;
    }
}

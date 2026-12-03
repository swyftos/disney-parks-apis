package p084r;

import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import p112x.u0;

/* JADX INFO: compiled from: MaxPreviewSize.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraCroppingQuirk f19638a;

    public k() {
        this((ExtraCroppingQuirk) b.b(ExtraCroppingQuirk.class));
    }

    public Size a(Size size) {
        Size sizeC;
        ExtraCroppingQuirk extraCroppingQuirk = this.f19638a;
        return (extraCroppingQuirk == null || (sizeC = extraCroppingQuirk.c(u0.b.PRIV)) == null || sizeC.getWidth() * sizeC.getHeight() <= size.getWidth() * size.getHeight()) ? size : sizeC;
    }

    k(ExtraCroppingQuirk extraCroppingQuirk) {
        this.f19638a = extraCroppingQuirk;
    }
}

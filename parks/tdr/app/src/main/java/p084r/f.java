package p084r;

import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import java.util.ArrayList;
import java.util.List;
import p112x.t0;

/* JADX INFO: compiled from: ExtraSupportedSurfaceCombinationsContainer.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExtraSupportedSurfaceCombinationsQuirk f19633a = (ExtraSupportedSurfaceCombinationsQuirk) b.b(ExtraSupportedSurfaceCombinationsQuirk.class);

    public List<t0> a(String str) {
        ExtraSupportedSurfaceCombinationsQuirk extraSupportedSurfaceCombinationsQuirk = this.f19633a;
        return extraSupportedSurfaceCombinationsQuirk == null ? new ArrayList() : extraSupportedSurfaceCombinationsQuirk.e(str);
    }
}

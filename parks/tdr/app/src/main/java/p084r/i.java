package p084r;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.Iterator;
import java.util.List;
import p098u.O;
import p112x.k0;

/* JADX INFO: compiled from: ForceCloseDeferrableSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19637c;

    public i(k0 k0Var, k0 k0Var2) {
        this.f19635a = k0Var2.a(TextureViewIsClosedQuirk.class);
        this.f19636b = k0Var.a(PreviewOrientationIncorrectQuirk.class);
        this.f19637c = k0Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public void a(List<DeferrableSurface> list) {
        if (!b() || list == null) {
            return;
        }
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        O.a("ForceCloseDeferrableSurface", "deferrableSurface closed");
    }

    public boolean b() {
        return this.f19635a || this.f19636b || this.f19637c;
    }
}

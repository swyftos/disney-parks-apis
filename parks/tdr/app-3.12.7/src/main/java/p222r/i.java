package p222r;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.Iterator;
import java.util.List;
import p261u.O;
import p300x.k0;

/* JADX INFO: compiled from: ForceCloseDeferrableSurface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f50914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f50915c;

    public i(k0 k0Var, k0 k0Var2) {
        this.f50913a = k0Var2.a(TextureViewIsClosedQuirk.class);
        this.f50914b = k0Var.a(PreviewOrientationIncorrectQuirk.class);
        this.f50915c = k0Var.a(ConfigureSurfaceToSecondarySessionFailQuirk.class);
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
        return this.f50913a || this.f50914b || this.f50915c;
    }
}

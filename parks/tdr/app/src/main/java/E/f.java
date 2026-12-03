package E;

import android.media.MediaCodec;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p098u.X;

/* JADX INFO: compiled from: SurfaceSorter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f782a;

    public f() {
        this.f782a = androidx.camera.core.internal.compat.quirk.a.b(SurfaceOrderQuirk.class) != null;
    }

    public static /* synthetic */ int a(f fVar, w.f fVar2, w.f fVar3) {
        fVar.getClass();
        return fVar.b(fVar2.f()) - fVar.b(fVar3.f());
    }

    private int b(DeferrableSurface deferrableSurface) {
        if (deferrableSurface.g() == MediaCodec.class) {
            return 2;
        }
        return deferrableSurface.g() == X.class ? 0 : 1;
    }

    public void c(List<w.f> list) {
        if (this.f782a) {
            Collections.sort(list, new Comparator() { // from class: E.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return f.a(this.f781a, (w.f) obj, (w.f) obj2);
                }
            });
        }
    }
}

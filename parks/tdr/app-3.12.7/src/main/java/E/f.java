package E;

import android.media.MediaCodec;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p261u.X;

/* JADX INFO: compiled from: SurfaceSorter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1776a;

    public f() {
        this.f1776a = androidx.camera.core.internal.compat.quirk.a.b(SurfaceOrderQuirk.class) != null;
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
        if (this.f1776a) {
            Collections.sort(list, new Comparator() { // from class: E.e
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return f.a(this.f1775a, (w.f) obj, (w.f) obj2);
                }
            });
        }
    }
}

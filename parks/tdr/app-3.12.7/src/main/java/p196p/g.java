package p196p;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Set;
import p146l0.h;
import p183o.k;
import p261u.C5151x;

/* JADX INFO: compiled from: DynamicRangesCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f49807a;

    /* JADX INFO: compiled from: DynamicRangesCompat.java */
    interface a {
        DynamicRangeProfiles a();

        Set<C5151x> b(C5151x c5151x);

        Set<C5151x> c();
    }

    g(a aVar) {
        this.f49807a = aVar;
    }

    public static g a(k kVar) {
        g gVarE = Build.VERSION.SDK_INT >= 33 ? e(f.a(kVar.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return gVarE == null ? i.f49809a : gVarE;
    }

    public static g e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        h.j(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new g(new h(dynamicRangeProfiles));
    }

    public Set<C5151x> b(C5151x c5151x) {
        return this.f49807a.b(c5151x);
    }

    public Set<C5151x> c() {
        return this.f49807a.c();
    }

    public DynamicRangeProfiles d() {
        h.j(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f49807a.a();
    }
}

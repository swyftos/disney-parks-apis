package p074p;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.os.Build;
import java.util.Set;
import p062m0.h;
import p070o.k;
import p098u.C1402x;

/* JADX INFO: compiled from: DynamicRangesCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f19256a;

    /* JADX INFO: compiled from: DynamicRangesCompat.java */
    interface a {
        DynamicRangeProfiles a();

        Set<C1402x> b(C1402x c1402x);

        Set<C1402x> c();
    }

    g(a aVar) {
        this.f19256a = aVar;
    }

    public static g a(k kVar) {
        g gVarE = Build.VERSION.SDK_INT >= 33 ? e(f.a(kVar.a(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES))) : null;
        return gVarE == null ? i.f19258a : gVarE;
    }

    public static g e(DynamicRangeProfiles dynamicRangeProfiles) {
        if (dynamicRangeProfiles == null) {
            return null;
        }
        h.j(Build.VERSION.SDK_INT >= 33, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.");
        return new g(new h(dynamicRangeProfiles));
    }

    public Set<C1402x> b(C1402x c1402x) {
        return this.f19256a.b(c1402x);
    }

    public Set<C1402x> c() {
        return this.f19256a.c();
    }

    public DynamicRangeProfiles d() {
        h.j(Build.VERSION.SDK_INT >= 33, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher.");
        return this.f19256a.a();
    }
}

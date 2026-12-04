package p084r;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.impl.k;
import p061m.a;
import p112x.k0;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AeFpsRange.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1378a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Range<Integer> f19628a;

    public C1378a(k0 k0Var) {
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) k0Var.b(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.f19628a = null;
        } else {
            this.f19628a = aeFpsRangeLegacyQuirk.d();
        }
    }

    public void a(a.C0191a c0191a) {
        Range<Integer> range = this.f19628a;
        if (range != null) {
            c0191a.g(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, k.c.REQUIRED);
        }
    }
}

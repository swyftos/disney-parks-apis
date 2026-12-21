package p222r;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.camera.camera2.internal.compat.quirk.AeFpsRangeLegacyQuirk;
import androidx.camera.core.impl.k;
import p158m.a;
import p300x.k0;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AeFpsRange.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C4868a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Range<Integer> f50906a;

    public C4868a(k0 k0Var) {
        AeFpsRangeLegacyQuirk aeFpsRangeLegacyQuirk = (AeFpsRangeLegacyQuirk) k0Var.b(AeFpsRangeLegacyQuirk.class);
        if (aeFpsRangeLegacyQuirk == null) {
            this.f50906a = null;
        } else {
            this.f50906a = aeFpsRangeLegacyQuirk.d();
        }
    }

    public void a(a.C0445a c0445a) {
        Range<Integer> range = this.f50906a;
        if (range != null) {
            c0445a.g(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range, k.c.REQUIRED);
        }
    }
}

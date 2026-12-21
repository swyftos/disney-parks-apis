package p222r;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import java.util.Iterator;
import java.util.List;
import p158m.a;

/* JADX INFO: compiled from: TorchStateReset.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f50940a;

    public z() {
        this.f50940a = b.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public i a(i iVar) {
        i.a aVar = new i.a();
        aVar.u(iVar.k());
        Iterator<DeferrableSurface> it = iVar.i().iterator();
        while (it.hasNext()) {
            aVar.f(it.next());
        }
        aVar.e(iVar.g());
        a.C0445a c0445a = new a.C0445a();
        c0445a.f(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c0445a.c());
        return aVar.h();
    }

    public boolean b(List<CaptureRequest> list, boolean z10) {
        if (!this.f50940a || !z10) {
            return false;
        }
        Iterator<CaptureRequest> it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next().get(CaptureRequest.FLASH_MODE);
            if (num != null && num.intValue() == 2) {
                return true;
            }
        }
        return false;
    }
}

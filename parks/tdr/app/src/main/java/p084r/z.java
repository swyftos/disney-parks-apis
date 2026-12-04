package p084r;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.camera2.internal.compat.quirk.b;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i;
import java.util.Iterator;
import java.util.List;
import p061m.a;

/* JADX INFO: compiled from: TorchStateReset.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f19662a;

    public z() {
        this.f19662a = b.b(TorchIsClosedAfterImageCapturingQuirk.class) != null;
    }

    public i a(i iVar) {
        i.a aVar = new i.a();
        aVar.u(iVar.k());
        Iterator<DeferrableSurface> it = iVar.i().iterator();
        while (it.hasNext()) {
            aVar.f(it.next());
        }
        aVar.e(iVar.g());
        a.C0191a c0191a = new a.C0191a();
        c0191a.f(CaptureRequest.FLASH_MODE, 0);
        aVar.e(c0191a.c());
        return aVar.h();
    }

    public boolean b(List<CaptureRequest> list, boolean z4) {
        if (!this.f19662a || !z4) {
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

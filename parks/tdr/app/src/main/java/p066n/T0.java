package p066n;

import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p112x.AbstractC1447h;
import p112x.C1448i;

/* JADX INFO: compiled from: CaptureCallbackConverter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class T0 {
    static CameraCaptureSession.CaptureCallback a(AbstractC1447h abstractC1447h) {
        if (abstractC1447h == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(abstractC1447h, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : T.a(arrayList);
    }

    static void b(AbstractC1447h abstractC1447h, List<CameraCaptureSession.CaptureCallback> list) {
        if (abstractC1447h instanceof C1448i.a) {
            Iterator<AbstractC1447h> it = ((C1448i.a) abstractC1447h).f().iterator();
            while (it.hasNext()) {
                b(it.next(), list);
            }
        } else if (abstractC1447h instanceof S0) {
            list.add(((S0) abstractC1447h).g());
        } else {
            list.add(new R0(abstractC1447h));
        }
    }
}

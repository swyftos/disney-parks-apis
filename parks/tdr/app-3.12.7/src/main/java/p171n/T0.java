package p171n;

import android.hardware.camera2.CameraCaptureSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p300x.AbstractC5660h;
import p300x.C5661i;

/* JADX INFO: compiled from: CaptureCallbackConverter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class T0 {
    static CameraCaptureSession.CaptureCallback a(AbstractC5660h abstractC5660h) {
        if (abstractC5660h == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        b(abstractC5660h, arrayList);
        return arrayList.size() == 1 ? (CameraCaptureSession.CaptureCallback) arrayList.get(0) : T.a(arrayList);
    }

    static void b(AbstractC5660h abstractC5660h, List<CameraCaptureSession.CaptureCallback> list) {
        if (abstractC5660h instanceof C5661i.a) {
            Iterator<AbstractC5660h> it = ((C5661i.a) abstractC5660h).f().iterator();
            while (it.hasNext()) {
                b(it.next(), list);
            }
        } else if (abstractC5660h instanceof S0) {
            list.add(((S0) abstractC5660h).g());
        } else {
            list.add(new R0(abstractC5660h));
        }
    }
}

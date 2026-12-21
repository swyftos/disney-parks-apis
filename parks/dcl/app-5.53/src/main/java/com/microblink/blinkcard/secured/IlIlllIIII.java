package com.microblink.blinkcard.secured;

import android.hardware.camera2.CameraCharacteristics;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIlllIIII {
    public boolean llIIlIlIIl = false;
    public final AtomicReference IlIllIlIIl = new AtomicReference(null);
    public AtomicBoolean IllIIIllII = new AtomicBoolean(false);
    public AtomicInteger llIIIlllll = new AtomicInteger(0);

    public final void llIIlIlIIl(CameraCharacteristics cameraCharacteristics) {
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            throw new RuntimeException("Unable to obtain information about LED torch availability. This is a bug in device!");
        }
        this.llIIlIlIIl = bool.booleanValue();
    }
}

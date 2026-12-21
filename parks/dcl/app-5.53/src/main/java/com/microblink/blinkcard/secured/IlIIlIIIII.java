package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.hardware.camera.Camera1Frame;
import com.microblink.blinkcard.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIIlIIIII extends lIIllllIII {
    public HashMap IllIIIIllI;
    public final /* synthetic */ IlllIIIllI lIlIIIIlIl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IlIIlIIIII(IlllIIIllI illlIIIllI, lllIIlIIlI llliiliili, int i) {
        super(llliiliili, i);
        this.lIlIIIIlIl = illlIIIllI;
        this.IllIIIIllI = null;
        this.IllIIIIllI = new HashMap(i);
    }

    public final void finalize() throws Throwable {
        HashMap map = this.IllIIIIllI;
        if (map != null) {
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                ((Camera1Frame) this.IllIIIIllI.get((byte[]) it.next())).lIlIIIIlIl();
            }
            this.IllIIIIllI.clear();
        }
        this.IllIIIIllI = null;
        super.finalize();
    }

    @Override // com.microblink.blinkcard.secured.lIIllllIII
    public final synchronized llllllIllI llIIlIlIIl() {
        Camera1Frame camera1Frame;
        camera1Frame = (Camera1Frame) super.llIIlIlIIl();
        this.IllIIIIllI.put(camera1Frame.llIIlIlIIl, camera1Frame);
        Log.d(this.lIlIIIIlIl, "Creating new camera preview frame", new Object[0]);
        return camera1Frame;
    }
}

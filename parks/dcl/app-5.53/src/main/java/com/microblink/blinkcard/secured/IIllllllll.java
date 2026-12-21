package com.microblink.blinkcard.secured;

import android.view.SurfaceHolder;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IIllllllll implements SurfaceHolder.Callback {
    public final /* synthetic */ IIIIlIllIl llIIlIlIIl;

    public IIllllllll(IIIIlIllIl iIIIlIllIl) {
        this.llIIlIlIIl = iIIIlIllIl;
    }

    public final void llIIlIlIIl() {
        this.llIIlIlIIl.IlIllIlIIl.llIIlIlIIl.IllIIlIIII();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Log.d(this, "Surface changed to size: {}x{}, format: {}", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i));
        IIIIlIllIl iIIIlIllIl = this.llIIlIlIIl;
        IllIllIlll illIllIlll = iIIIlIllIl.lIlIIIIlIl;
        if (illIllIlll == null || illIllIlll.llIIlIlIIl != i2 || illIllIlll.IlIllIlIIl != i3 || iIIIlIllIl.IllIIIllII == null) {
            return;
        }
        Log.d(this, "Setting surface holder fixed size to {}", illIllIlll);
        IIIIlIllIl iIIIlIllIl2 = this.llIIlIlIIl;
        SurfaceHolder surfaceHolder2 = iIIIlIllIl2.IllIIIllII;
        IllIllIlll illIllIlll2 = iIIIlIllIl2.lIlIIIIlIl;
        surfaceHolder2.setFixedSize(illIllIlll2.llIIlIlIIl, illIllIlll2.IlIllIlIIl);
        IIIIlIllIl iIIIlIllIl3 = this.llIIlIlIIl;
        iIIIlIllIl3.llIIIlllll = true;
        iIIIlIllIl3.llIIlIlIIl.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IIllllllll$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Log.i(this, "Surface has been created!", new Object[0]);
        IIIIlIllIl iIIIlIllIl = this.llIIlIlIIl;
        iIIIlIllIl.IllIIIllII = surfaceHolder;
        IllIllIlll illIllIlll = iIIIlIllIl.lIlIIIIlIl;
        if (illIllIlll != null) {
            surfaceHolder.setFixedSize(illIllIlll.llIIlIlIIl, illIllIlll.IlIllIlIIl);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Log.i(this, "Surface is being destroyed", new Object[0]);
        if (this.llIIlIlIIl.IllIIIllII != null) {
            Log.i(this, "Removing callback from surface holder", new Object[0]);
            this.llIIlIlIIl.IllIIIllII.removeCallback(this);
            this.llIIlIlIIl.IllIIIllII = null;
        }
    }
}

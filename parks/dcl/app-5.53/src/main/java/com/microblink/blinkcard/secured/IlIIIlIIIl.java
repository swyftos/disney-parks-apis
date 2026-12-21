package com.microblink.blinkcard.secured;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.microblink.blinkcard.util.Log;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIIIlIIIl implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ IIIIlIllIl llIIlIlIIl;

    public IlIIIlIIIl(IIIIlIllIl iIIIlIllIl) {
        this.llIIlIlIIl = iIIIlIllIl;
    }

    public final void IlIllIlIIl(SurfaceTexture surfaceTexture) {
        IIIIlIllIl iIIIlIllIl = this.llIIlIlIIl;
        iIIIlIllIl.IllIIIIllI = surfaceTexture;
        iIIIlIllIl.IlIllIlIIl.llIIlIlIIl.IllIIlIIII();
    }

    public final /* synthetic */ void llIIlIlIIl(SurfaceTexture surfaceTexture) {
        this.llIIlIlIIl.IllIIIIllI = surfaceTexture;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(final SurfaceTexture surfaceTexture, int i, int i2) {
        Log.i(this, "SurfaceTexture has become available (size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.llIIlIlIIl.IlIllIlIIl.llIIlIlIIl.IlIlIlIIlI.get()) {
            return;
        }
        this.llIIlIlIIl.llIIlIlIIl.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IlIIIlIIIl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl(surfaceTexture);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Log.i(this, "SurfaceTexture is about to be destroyed", new Object[0]);
        IIIIlIlIll iIIIlIlIll = this.llIIlIlIIl.llIIlIlIIl;
        if (iIIIlIlIll == null) {
            Log.i(this, "Immediately releasing SurfaceTexture", new Object[0]);
            return true;
        }
        iIIIlIlIll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IlIIIlIIIl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl();
            }
        });
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(final SurfaceTexture surfaceTexture, int i, int i2) {
        Log.i(this, "SurfaceTexture has changed size (new size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.llIIlIlIIl.IlIllIlIIl.llIIlIlIIl.IlIlIlIIlI.get()) {
            return;
        }
        this.llIIlIlIIl.llIIlIlIIl.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IlIIIlIIIl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl(surfaceTexture);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void llIIlIlIIl() {
        if (this.llIIlIlIIl.IllIIIIllI != null) {
            Log.i(this, "Releasing SurfaceTexture", new Object[0]);
            this.llIIlIlIIl.IllIIIIllI.release();
            this.llIIlIlIIl.IllIIIIllI = null;
        }
    }
}

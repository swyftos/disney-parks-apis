package com.microblink.blinkcard.secured;

import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.Display;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.WindowManager;
import com.microblink.blinkcard.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class IlIlIlIIlI implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener, llIllIlIlI {
    public final llIlIlllll IlIllIlIIl;
    public final IlIlllllII IllIIIllII;
    public final llIIllllIl llIIlIlIIl;
    public int llIIIlllll = 0;
    public int IllIIIIllI = 0;
    public SurfaceHolder lIlIIIIlIl = null;
    public SurfaceTexture llIIlIIlll = null;

    public IlIlIlIIlI(llIIllllIl lliillllil, llIlIlllll llililllll, IlIlllllII ilIlllllII) {
        this.llIIlIlIIl = lliillllil;
        this.IlIllIlIIl = llililllll;
        this.IllIIIllII = ilIlllllII;
    }

    @Override // com.microblink.blinkcard.secured.llIllIlIlI
    public final TextureView.SurfaceTextureListener IlIllIlIIl() {
        return this;
    }

    public final /* synthetic */ void IlIllIlIIl(SurfaceTexture surfaceTexture, int i, int i2) {
        this.llIIlIIlll = surfaceTexture;
        this.llIIIlllll = i;
        this.IllIIIIllI = i2;
        this.IllIIIllII.IlIllIlIIl();
    }

    public final /* synthetic */ void IllIIIllII() {
        if (this.llIIlIIlll != null) {
            Log.i(this, "Releasing SurfaceTexture", new Object[0]);
            this.llIIlIIlll.release();
            this.llIIlIIlll = null;
        }
    }

    @Override // com.microblink.blinkcard.secured.llIllIlIlI
    public final SurfaceHolder.Callback llIIlIlIIl() {
        return this;
    }

    public final /* synthetic */ void llIIlIlIIl(SurfaceTexture surfaceTexture, int i, int i2) {
        this.llIIlIIlll = surfaceTexture;
        this.llIIIlllll = i;
        this.IllIIIIllI = i2;
        this.IllIIIllII.IlIllIlIIl();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(final SurfaceTexture surfaceTexture, final int i, final int i2) {
        Log.i(this, "SurfaceTexture has become available (size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.IllIIIllII.llIIlIlIIl.lIlIIIIlIl) {
            return;
        }
        this.IlIllIlIIl.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IlIlIlIIlI$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.llIIlIlIIl(surfaceTexture, i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Log.i(this, "SurfaceTexture is about to be destroyed", new Object[0]);
        llIlIlllll llililllll = this.IlIllIlIIl;
        if (llililllll != null) {
            llililllll.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IlIlIlIIlI$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.IllIIIllII();
                }
            });
            return false;
        }
        Log.i(this, "Immediately releasing SurfaceTexture", new Object[0]);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(final SurfaceTexture surfaceTexture, final int i, final int i2) {
        Log.i(this, "SurfaceTexture has changed size (new size: {}x{})", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.IllIIIllII.llIIlIlIIl.lIlIIIIlIl) {
            return;
        }
        this.IlIllIlIIl.llIIlIlIIl(new Runnable() { // from class: com.microblink.blinkcard.secured.IlIlIlIIlI$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.IlIllIlIIl(surfaceTexture, i, i2);
            }
        });
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Log.d(this, "Surface changed to size: {}x{}, format: {}", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i));
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Log.i(this, "Surface has been created!", new Object[0]);
        Display defaultDisplay = ((WindowManager) this.llIIlIlIIl.IlIllIlIIl.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i = point.x;
        int i2 = point.y;
        this.lIlIIIIlIl = surfaceHolder;
        this.llIIIlllll = i;
        this.IllIIIIllI = i2;
        this.IllIIIllII.IlIllIlIIl();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Log.i(this, "Surface is being destroyed", new Object[0]);
        if (this.lIlIIIIlIl != null) {
            Log.i(this, "Removing callback from surface holder", new Object[0]);
            this.lIlIIIIlIl.removeCallback(this);
            this.lIlIIIIlIl = null;
        }
    }

    public final void llIIlIlIIl(Camera camera) throws IOException {
        SurfaceHolder surfaceHolder = this.lIlIIIIlIl;
        if (surfaceHolder != null) {
            camera.setPreviewDisplay(surfaceHolder);
        } else {
            camera.setPreviewTexture(this.llIIlIIlll);
        }
    }
}

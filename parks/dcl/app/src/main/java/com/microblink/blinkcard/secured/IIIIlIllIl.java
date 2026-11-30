package com.microblink.blinkcard.secured;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public final class IIIIlIllIl implements llIllIlIlI {
    public final IIlIlllIIl IlIllIlIIl;
    public IllIllIlll lIlIIIIlIl;
    public final IIIIlIlIll llIIlIlIIl;
    public SurfaceHolder IllIIIllII = null;
    public boolean llIIIlllll = false;
    public SurfaceTexture IllIIIIllI = null;
    public final IIllllllll llIIlIIlll = new IIllllllll(this);
    public final IlIIIlIIIl IIlIIIllIl = new IlIIIlIIIl(this);

    public IIIIlIllIl(IIIIlIlIll iIIIlIlIll, IIlIlllIIl iIlIlllIIl) {
        this.llIIlIlIIl = iIIIlIlIll;
        this.IlIllIlIIl = iIlIlllIIl;
    }

    @Override // com.microblink.blinkcard.secured.llIllIlIlI
    public final TextureView.SurfaceTextureListener IlIllIlIIl() {
        return this.IIlIIIllIl;
    }

    public final Surface IllIIIllII() {
        SurfaceHolder surfaceHolder = this.IllIIIllII;
        if (surfaceHolder != null) {
            return surfaceHolder.getSurface();
        }
        SurfaceTexture surfaceTexture = this.IllIIIIllI;
        IllIllIlll illIllIlll = this.lIlIIIIlIl;
        surfaceTexture.setDefaultBufferSize(illIllIlll.llIIlIlIIl, illIllIlll.IlIllIlIIl);
        return new Surface(this.IllIIIIllI);
    }

    public final void llIIIlllll() {
        SurfaceHolder surfaceHolder = this.IllIIIllII;
        if (surfaceHolder != null) {
            IllIllIlll illIllIlll = this.lIlIIIIlIl;
            surfaceHolder.setFixedSize(illIllIlll.llIIlIlIIl, illIllIlll.IlIllIlIIl);
        }
    }

    public final void llIIlIlIIl(IllIllIlll illIllIlll, IlIIlIIIll ilIIlIIIll) {
        this.lIlIIIIlIl = illIllIlll;
        if (this.IllIIIllII != null) {
            ilIIlIIIll.llIIlIlIIl.post(new Runnable() { // from class: com.microblink.blinkcard.secured.IIIIlIllIl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.llIIIlllll();
                }
            });
        }
    }

    @Override // com.microblink.blinkcard.secured.llIllIlIlI
    public final SurfaceHolder.Callback llIIlIlIIl() {
        return this.llIIlIIlll;
    }
}

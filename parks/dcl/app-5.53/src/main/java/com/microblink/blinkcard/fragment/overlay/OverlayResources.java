package com.microblink.blinkcard.fragment.overlay;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract class OverlayResources {
    private final TypedArray IlIllIlIIl;
    private final TypedArray llIIlIlIIl;

    public OverlayResources(Context context, int i, int i2) {
        this.llIIlIlIIl = context.obtainStyledAttributes(i, IlIllIlIIl());
        this.IlIllIlIIl = context.obtainStyledAttributes(i2, IlIllIlIIl());
    }

    protected final Drawable IlIllIlIIl(int i) {
        Drawable drawable = this.llIIlIlIIl.getDrawable(i);
        return drawable != null ? drawable : this.IlIllIlIIl.getDrawable(i);
    }

    protected abstract int[] IlIllIlIIl();

    protected final int IllIIIllII(int i) {
        int resourceId = this.llIIlIlIIl.getResourceId(i, 0);
        return resourceId != 0 ? resourceId : this.IlIllIlIIl.getResourceId(i, 0);
    }

    protected final int llIIlIlIIl(int i) {
        int color = this.llIIlIlIIl.getColor(i, 0);
        return color != 0 ? color : this.IlIllIlIIl.getColor(i, 0);
    }

    protected final void llIIlIlIIl() {
        this.llIIlIlIIl.recycle();
        this.IlIllIlIIl.recycle();
    }
}

package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.view.surface.CameraSurface;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public abstract /* synthetic */ class lIlIllIIll {
    public static final /* synthetic */ int[] llIIlIlIIl;

    static {
        int[] iArr = new int[CameraSurface.values().length];
        llIIlIlIIl = iArr;
        try {
            iArr[CameraSurface.SURFACE_SURFACE_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            llIIlIlIIl[CameraSurface.SURFACE_TEXTURE_VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            llIIlIlIIl[CameraSurface.SURFACE_DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

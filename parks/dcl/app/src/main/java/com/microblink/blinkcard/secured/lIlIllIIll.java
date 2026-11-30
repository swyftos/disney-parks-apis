package com.microblink.blinkcard.secured;

import com.microblink.blinkcard.view.surface.CameraSurface;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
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

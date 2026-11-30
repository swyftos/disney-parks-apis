package xg0;

import com.microblink.blinkcard.view.surface.CameraSurface;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public abstract /* synthetic */ class o3 {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CameraSurface.values().length];
        a = iArr;
        try {
            iArr[CameraSurface.SURFACE_SURFACE_VIEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[CameraSurface.SURFACE_TEXTURE_VIEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[CameraSurface.SURFACE_DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

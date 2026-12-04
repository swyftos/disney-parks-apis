package androidx.camera.core.impl.utils;

import android.view.Surface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SurfaceUtil {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7535a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7536b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f7537c = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    public static a a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        a aVar = new a();
        aVar.f7535a = iArrNativeGetSurfaceInfo[0];
        aVar.f7536b = iArrNativeGetSurfaceInfo[1];
        aVar.f7537c = iArrNativeGetSurfaceInfo[2];
        return aVar;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}

package androidx.camera.core.impl.utils;

import android.view.Surface;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class SurfaceUtil {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16887a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16888b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16889c = 0;
    }

    static {
        System.loadLibrary("surface_util_jni");
    }

    public static a a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        a aVar = new a();
        aVar.f16887a = iArrNativeGetSurfaceInfo[0];
        aVar.f16888b = iArrNativeGetSurfaceInfo[1];
        aVar.f16889c = iArrNativeGetSurfaceInfo[2];
        return aVar;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}

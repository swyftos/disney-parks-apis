package com.vuforia.VuforiaUnityPlayer;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public class VuforiaInitializer {
    private static final String NATIVE_LIB_UNITYPLAYER = "VuforiaUnityPlayer";

    private static boolean loadLibrary(String str) {
        try {
            System.loadLibrary(str);
            return true;
        } catch (SecurityException unused) {
            DebugLog.LOGE("The library lib" + str + ".so was not allowed to be loaded");
            return false;
        } catch (UnsatisfiedLinkError e) {
            DebugLog.LOGE("The library lib" + str + ".so could not be loaded: " + e.toString());
            return false;
        }
    }

    public static void loadNativeLibraries() {
        loadLibrary(NATIVE_LIB_UNITYPLAYER);
    }
}

package org.minidns.util;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PlatformDetection {
    private static Boolean android;

    public static boolean isAndroid() {
        if (android == null) {
            try {
                Class.forName("android.Manifest");
                android = Boolean.TRUE;
            } catch (Exception unused) {
                android = Boolean.FALSE;
            }
        }
        return android.booleanValue();
    }
}

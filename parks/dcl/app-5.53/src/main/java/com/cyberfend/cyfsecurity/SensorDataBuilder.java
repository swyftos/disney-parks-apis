package com.cyberfend.cyfsecurity;

import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
final class SensorDataBuilder {
    private static final FpX ASkEYG = new SensorDataBuilder();
    public static boolean isLoadLibraryFailure;

    static {
        isLoadLibraryFailure = false;
        try {
            System.loadLibrary(CircleProgressBar.zw("xn~bL@NFR"));
        } catch (Exception | UnsatisfiedLinkError unused) {
            isLoadLibraryFailure = true;
        }
    }

    SensorDataBuilder() {
    }

    static SensorDataBuilder getInstance() {
        return ASkEYG;
    }

    public native synchronized String buildN(ArrayList<Pair<String, String>> arrayList);

    public native synchronized void decryptN();

    public native synchronized void encryptKeyN();

    public final void initialize() {
        new Thread(new Runnable() { // from class: com.cyberfend.cyfsecurity.SensorDataBuilder.1
            @Override // java.lang.Runnable
            public void run() {
                if (SensorDataBuilder.isLoadLibraryFailure) {
                    return;
                }
                SensorDataBuilder.this.initializeKeyN();
            }
        }).start();
    }

    public native synchronized void initializeKeyN();
}

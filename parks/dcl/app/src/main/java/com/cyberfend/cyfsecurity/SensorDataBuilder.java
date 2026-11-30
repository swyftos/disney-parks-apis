package com.cyberfend.cyfsecurity;

import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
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

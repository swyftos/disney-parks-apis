package com.snap.camerakit.internal;

import org.conscrypt.Conscrypt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fq4 {
    public static boolean a() {
        Conscrypt.Version version = Conscrypt.version();
        if (version.major() != 2) {
            return version.major() > 2;
        }
        if (version.minor() != 1) {
            return version.minor() > 1;
        }
        return version.patch() >= 0;
    }

    public static boolean b() {
        return fa5.d;
    }
}

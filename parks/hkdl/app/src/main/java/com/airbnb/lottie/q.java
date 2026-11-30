package com.airbnb.lottie;

import android.annotation.SuppressLint;
import android.os.Build;
import java.util.HashSet;
import ud.z;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class q {
    private final HashSet<z> a = new HashSet<>();

    q() {
    }

    @SuppressLint({"DefaultLocale"})
    public boolean a(z zVar, boolean z) {
        if (!z) {
            return this.a.remove(zVar);
        }
        if (Build.VERSION.SDK_INT >= zVar.minRequiredSdkVersion) {
            return this.a.add(zVar);
        }
        ie.e.c(String.format("%s is not supported pre SDK %d", zVar.name(), Integer.valueOf(zVar.minRequiredSdkVersion)));
        return false;
    }

    public boolean b(z zVar) {
        return this.a.contains(zVar);
    }
}

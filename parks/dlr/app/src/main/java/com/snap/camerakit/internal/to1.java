package com.snap.camerakit.internal;

import android.os.Trace;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class to1 {
    public static void a() {
        if (up3.a >= 18) {
            Trace.endSection();
        }
    }

    public static void b(String str) {
        if (up3.a >= 18) {
            Trace.beginSection(str);
        }
    }
}

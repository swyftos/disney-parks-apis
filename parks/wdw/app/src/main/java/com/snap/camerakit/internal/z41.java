package com.snap.camerakit.internal;

import android.media.MediaFormat;

/* JADX INFO: loaded from: classes31.dex */
public abstract class z41 {
    public static void a(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }
}

package com.snap.camerakit.internal;

import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class n26 {
    public static final HashSet a = new HashSet();
    public static String b = "goog.exo.core";

    public static synchronized void a(String str) {
        if (a.add(str)) {
            b += ", " + str;
        }
    }
}

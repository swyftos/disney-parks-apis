package com.snap.camerakit.internal;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bv {
    public static bv b;
    public final List a = Collections.EMPTY_LIST;

    public static synchronized bv a() {
        try {
            if (b == null) {
                b = new bv();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}

package com.snap.camerakit.internal;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v85 {
    public static final v85 b;
    public static final v85 c;
    public final CancellationException a;

    static {
        if (je0.d) {
            c = null;
            b = null;
        } else {
            c = new v85(false, null);
            b = new v85(true, null);
        }
    }

    public v85(boolean z, CancellationException cancellationException) {
        this.a = cancellationException;
    }
}

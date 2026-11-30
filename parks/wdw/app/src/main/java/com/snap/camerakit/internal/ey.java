package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes31.dex */
public final class ey extends IOException {
    public ey(Throwable th) {
        super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
    }
}

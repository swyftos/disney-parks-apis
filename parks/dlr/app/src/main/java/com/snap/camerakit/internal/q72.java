package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class q72 extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q72(String str) {
        super(str);
        vc0.j(str, "message");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q72(String str, Exception exc) {
        super(str, exc);
        vc0.j(str, "message");
    }
}

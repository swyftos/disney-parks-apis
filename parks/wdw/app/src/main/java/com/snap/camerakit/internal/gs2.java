package com.snap.camerakit.internal;

/* JADX INFO: loaded from: classes31.dex */
public final class gs2 extends RuntimeException {
    public gs2() {
        super("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
    }
}

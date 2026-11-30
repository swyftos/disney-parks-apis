package com.snap.camerakit.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class el5 implements c01 {
    @Override // com.snap.camerakit.internal.c01
    public final void a(Object obj) {
        ((ExecutorService) ((Executor) obj)).shutdown();
    }

    @Override // com.snap.camerakit.internal.c01
    public final Object a() {
        return Executors.newCachedThreadPool(hi2.h("grpc-okhttp-%d"));
    }
}

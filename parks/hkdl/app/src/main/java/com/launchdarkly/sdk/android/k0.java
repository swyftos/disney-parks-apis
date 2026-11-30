package com.launchdarkly.sdk.android;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class k0 {
    private volatile Callable<Void> a = null;
    private final ExecutorService b = Executors.newSingleThreadExecutor();

    k0() {
    }
}

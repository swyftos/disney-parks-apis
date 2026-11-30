package com.baidu.location.b;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f11565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f11566b;

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static z f11567a = new z();
    }

    private z() {
        this.f11565a = null;
        this.f11566b = null;
    }

    public static z a() {
        return b.f11567a;
    }

    public synchronized ExecutorService b() {
        return this.f11565a;
    }

    public synchronized ExecutorService c() {
        return this.f11566b;
    }

    public void d() {
        ExecutorService executorService = this.f11565a;
        if (executorService != null) {
            executorService.shutdown();
        }
        ExecutorService executorService2 = this.f11566b;
        if (executorService2 != null) {
            executorService2.shutdown();
        }
    }
}

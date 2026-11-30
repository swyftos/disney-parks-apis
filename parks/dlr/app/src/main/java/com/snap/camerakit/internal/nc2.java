package com.snap.camerakit.internal;

import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class nc2 {
    public static final boolean a;

    static {
        boolean zEquals;
        try {
            String property = System.getProperty("rx3.purge-enabled");
            zEquals = property == null ? true : "true".equals(property);
        } catch (Throwable th) {
            lc4.a(th);
        }
        a = zEquals;
    }

    public static ScheduledThreadPoolExecutor a(hy0 hy0Var) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, hy0Var);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(a);
        return scheduledThreadPoolExecutor;
    }
}

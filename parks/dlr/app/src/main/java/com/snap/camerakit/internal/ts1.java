package com.snap.camerakit.internal;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class ts1 {
    public static final et4 a = new et4(ie0.b);

    public static ua0 a(y22 y22Var, int i) {
        y22 y22Var2 = (y22) a.getValue();
        vc0.j(y22Var, "<this>");
        vc0.j(y22Var2, "delayScheduler");
        if (y22Var2.equals(y22Var)) {
            throw new IllegalArgumentException("You cannot use the same scheduler for scheduling delayed tasks");
        }
        return new ua0(i, y22Var, y22Var2);
    }

    public static final jo0 b(ExecutorService executorService) {
        vc0.j(executorService, "<this>");
        y22 y22Var = l40.a;
        return new jo0(executorService);
    }
}

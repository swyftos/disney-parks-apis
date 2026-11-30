package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class nc5 {
    public static Object a(je0 je0Var) {
        Object obj;
        gt0.h(je0Var, "Future was expected to be done: %s", je0Var.isDone());
        boolean z = false;
        while (true) {
            try {
                obj = je0Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }
}

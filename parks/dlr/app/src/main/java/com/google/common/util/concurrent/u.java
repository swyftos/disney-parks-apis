package com.google.common.util.concurrent;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
final class u {
    static void a(Throwable th) {
        com.google.common.base.s.s(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}

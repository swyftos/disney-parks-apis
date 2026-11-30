package com.google.common.util.concurrent;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class u {
    static void a(Throwable th) {
        com.google.common.base.p.s(th);
        if (th instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}

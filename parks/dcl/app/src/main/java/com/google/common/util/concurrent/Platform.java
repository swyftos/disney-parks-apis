package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
final class Platform {
    static void restoreInterruptIfIsInterruptedException(Throwable t) {
        Preconditions.checkNotNull(t);
        if (t instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }

    private Platform() {
    }
}

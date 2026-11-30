package com.snap.camerakit.internal;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ti4 {
    public final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public final void a(final int i, final long j, final long j2) {
        for (final q64 q64Var : this.a) {
            if (!q64Var.c) {
                q64Var.a.post(new Runnable() { // from class: com.snap.camerakit.internal.li4
                    @Override // java.lang.Runnable
                    public final void run() {
                        q64Var.b.w0(i, j, j2);
                    }
                });
            }
        }
    }
}

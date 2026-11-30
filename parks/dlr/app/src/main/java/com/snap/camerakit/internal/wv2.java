package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Looper;
import com.snap.camerakit.common.Consumer;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wv2 implements Consumer {
    public final Handler a = new Handler(Looper.getMainLooper());

    public static final void b(Throwable th) throws Throwable {
        vc0.j(th, "$throwable");
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(final Throwable th) {
        vc0.j(th, "throwable");
        this.a.post(new Runnable() { // from class: com.snap.camerakit.internal.vv2
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                wv2.b(th);
            }
        });
    }
}

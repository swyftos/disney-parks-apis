package com.snap.camerakit.internal;

import android.os.Environment;
import android.os.StatFs;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kg5 implements Runnable {
    public final /* synthetic */ r8 a;
    public final /* synthetic */ cs1 b;

    public kg5(cs1 cs1Var, r8 r8Var) {
        this.a = r8Var;
        this.b = cs1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jA = this.a.a(TimeUnit.MILLISECONDS);
        StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
        this.b.a(new q10("internal", statFs.getTotalBytes(), statFs.getAvailableBytes(), jA));
        StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
        this.b.a(new q10("external", statFs2.getTotalBytes(), statFs2.getAvailableBytes(), jA));
    }
}

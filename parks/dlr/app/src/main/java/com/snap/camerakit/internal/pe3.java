package com.snap.camerakit.internal;

import android.app.ActivityManager;
import android.content.Context;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pe3 implements d03 {
    public final /* synthetic */ r8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cs1 c;
    public final /* synthetic */ Runtime d;

    public pe3(r8 r8Var, Context context, cs1 cs1Var, Runtime runtime) {
        this.a = r8Var;
        this.b = context;
        this.c = cs1Var;
        this.d = runtime;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        long jA = this.a.a(TimeUnit.MILLISECONDS);
        Object systemService = this.b.getSystemService("activity");
        vc0.g(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        this.c.a(new xp5("system", memoryInfo.totalMem, memoryInfo.availMem, jA));
        this.c.a(new xp5("runtime", this.d.totalMemory(), this.d.freeMemory(), jA));
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "disposed()");
        return m16Var;
    }
}

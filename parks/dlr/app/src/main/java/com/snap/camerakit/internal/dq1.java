package com.snap.camerakit.internal;

import android.content.Context;
import android.os.BatteryManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dq1 implements d03 {
    public final /* synthetic */ r8 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ cs1 c;

    public dq1(Context context, r8 r8Var, cs1 cs1Var) {
        this.a = r8Var;
        this.b = context;
        this.c = cs1Var;
    }

    @Override // com.snap.camerakit.internal.d03
    public final bd4 a() {
        return rf2.a(this);
    }

    @Override // com.snap.camerakit.internal.d03
    public final gc0 b() {
        long jA = this.a.a(TimeUnit.MILLISECONDS);
        Object systemService = this.b.getSystemService("batterymanager");
        vc0.g(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
        BatteryManager batteryManager = (BatteryManager) systemService;
        this.c.a(new dp3(jA, batteryManager.getIntProperty(4), batteryManager.isCharging()));
        m16 m16Var = m16.INSTANCE;
        vc0.i(m16Var, "disposed()");
        return m16Var;
    }
}

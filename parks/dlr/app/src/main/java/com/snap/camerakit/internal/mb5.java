package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class mb5 {
    public static final void a(wz3 wz3Var, cs1 cs1Var, a03 a03Var) {
        long j;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
        synchronized (wz3Var) {
            j = wz3Var.h;
        }
        cs1Var.a(new x15("disk_usage_kb", jConvert, j / 1000).a("content_type", a03Var.toString()));
        cs1Var.a(new x15("specified_cache_size_kb", jConvert, wz3Var.n() / 1000).a("content_type", a03Var.toString()));
        String[] list = wz3Var.a.list();
        cs1Var.a(new x15("cache_entry_count", jConvert, list != null ? ((long) list.length) - 1 : 0L).a("content_type", a03Var.toString()));
    }
}

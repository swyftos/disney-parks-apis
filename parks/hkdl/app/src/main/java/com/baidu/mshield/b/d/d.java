package com.baidu.mshield.b.d;

import android.annotation.SuppressLint;
import android.net.TrafficStats;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class d {
    @SuppressLint({"NewApi"})
    public static void a() {
        try {
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            com.baidu.mshield.b.c.a.a(th2);
        }
    }

    @SuppressLint({"NewApi"})
    public static void b() {
        try {
            TrafficStats.setThreadStatsTag(155648);
        } catch (Throwable th2) {
            com.baidu.mshield.b.c.a.a(th2);
        }
    }
}

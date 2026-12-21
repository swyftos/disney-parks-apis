package com.miwa.alv2core.ble;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f32385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f32386b;

    public a(Context context, String str) {
        this.f32385a = str;
        this.f32386b = context;
        if (!b.a(str)) {
            throw new IllegalArgumentException("Invalid SerialKey");
        }
    }

    private void a(Intent intent) {
        this.f32386b.startForegroundService(intent);
    }

    public void b(long j10, int i10, int i11, int i12) {
        Intent intent = new Intent();
        intent.setClassName(this.f32386b.getApplicationContext(), "com.miwa.alv2core.ble.Alv2Service");
        intent.setAction("action_auth");
        intent.putExtra("ext_key_id", j10);
        intent.putExtra("ext_rssi_th", i10);
        intent.putExtra("ext_common_rssi_th", i11);
        intent.putExtra("ext_scan_timeout", i12);
        intent.putExtra("ext_serial", this.f32385a);
        a(intent);
    }

    public void c() {
        Intent intent = new Intent();
        intent.setClassName(this.f32386b.getApplicationContext(), "com.miwa.alv2core.ble.Alv2Service");
        intent.setAction("action_scan_stop");
        intent.putExtra("ext_serial", this.f32385a);
        this.f32386b.startService(intent);
    }
}

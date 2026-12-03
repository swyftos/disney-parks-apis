package com.miwa.alv2core.ble;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private String a;
    private Context b;

    public a(Context context, String str) {
        this.a = str;
        this.b = context;
        if (!b.a(str)) {
            throw new IllegalArgumentException("Invalid SerialKey");
        }
    }

    private void a(Intent intent) {
        this.b.startForegroundService(intent);
    }

    public void b(long j, int i, int i2, int i3) {
        Intent intent = new Intent();
        intent.setClassName(this.b.getApplicationContext(), "com.miwa.alv2core.ble.Alv2Service");
        intent.setAction("action_auth");
        intent.putExtra("ext_key_id", j);
        intent.putExtra("ext_rssi_th", i);
        intent.putExtra("ext_common_rssi_th", i2);
        intent.putExtra("ext_scan_timeout", i3);
        intent.putExtra("ext_serial", this.a);
        a(intent);
    }

    public void c() {
        Intent intent = new Intent();
        intent.setClassName(this.b.getApplicationContext(), "com.miwa.alv2core.ble.Alv2Service");
        intent.setAction("action_scan_stop");
        intent.putExtra("ext_serial", this.a);
        this.b.startService(intent);
    }
}

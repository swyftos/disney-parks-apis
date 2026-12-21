package com.google.android.gms.measurement;

import S4.h;
import S4.i;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class AppMeasurementReceiver extends F0.a implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f29470c;

    @Override // S4.h
    public void a(Context context, Intent intent) {
        F0.a.c(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (this.f29470c == null) {
            this.f29470c = new i(this);
        }
        this.f29470c.a(context, intent);
    }
}

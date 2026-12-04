package com.google.android.gms.measurement;

import T4.h;
import T4.i;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class AppMeasurementReceiver extends G0.a implements h {
    private i c;

    @Override // T4.h
    public void a(Context context, Intent intent) {
        G0.a.c(context, intent);
    }

    public void onReceive(Context context, Intent intent) {
        if (this.c == null) {
            this.c = new i(this);
        }
        this.c.a(context, intent);
    }
}

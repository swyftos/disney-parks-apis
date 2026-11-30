package com.snap.camerakit.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y62 extends BroadcastReceiver {
    public final /* synthetic */ sg2 a;

    public y62(sg2 sg2Var) {
        this.a = sg2Var;
    }

    public static void a(sg2 sg2Var) {
        sg2Var.b(-1);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        final sg2 sg2Var = this.a;
        sg2Var.b.post(new Runnable() { // from class: com.snap.camerakit.internal.x62
            @Override // java.lang.Runnable
            public final void run() {
                y62.a(sg2Var);
            }
        });
    }
}

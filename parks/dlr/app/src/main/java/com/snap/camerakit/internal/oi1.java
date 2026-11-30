package com.snap.camerakit.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class oi1 extends BroadcastReceiver {
    public final /* synthetic */ x22 a;

    public oi1(x22 x22Var) {
        this.a = x22Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int iB = x22.b(context);
        int i = up3.a;
        if (i >= 29 && iB == 5) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                telephonyManager.getClass();
                ls1 ls1Var = new ls1(this.a);
                if (i < 31) {
                    telephonyManager.listen(ls1Var, 1);
                } else {
                    telephonyManager.listen(ls1Var, 1048576);
                }
                telephonyManager.listen(ls1Var, 0);
                return;
            } catch (RuntimeException unused) {
            }
        }
        x22.d(this.a, iB);
    }
}

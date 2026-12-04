package com.google.firebase.iid;

import X4.C0769m;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.AbstractC0774b;
import com.google.android.gms.cloudmessaging.C0773a;
import com.google.firebase.messaging.C1460m;
import com.google.firebase.messaging.L;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC0774b {
    private static Intent f(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.AbstractC0774b
    protected int b(Context context, C0773a c0773a) {
        try {
            return ((Integer) C0769m.a(new C1460m(context).g(c0773a.h()))).intValue();
        } catch (InterruptedException | ExecutionException e) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e);
            return 500;
        }
    }

    @Override // com.google.android.gms.cloudmessaging.AbstractC0774b
    protected void c(Context context, Bundle bundle) {
        Intent intentF = f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (L.E(intentF)) {
            L.v(intentF);
        }
    }
}

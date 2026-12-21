package com.google.firebase.iid;

import W4.C2005m;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.AbstractC2563b;
import com.google.android.gms.cloudmessaging.C2562a;
import com.google.firebase.messaging.C3249m;
import com.google.firebase.messaging.L;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC2563b {
    private static Intent f(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.AbstractC2563b
    protected int b(Context context, C2562a c2562a) {
        try {
            return ((Integer) C2005m.a(new C3249m(context).g(c2562a.h()))).intValue();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e10);
            return 500;
        }
    }

    @Override // com.google.android.gms.cloudmessaging.AbstractC2563b
    protected void c(Context context, Bundle bundle) {
        Intent intentF = f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (L.E(intentF)) {
            L.v(intentF);
        }
    }
}

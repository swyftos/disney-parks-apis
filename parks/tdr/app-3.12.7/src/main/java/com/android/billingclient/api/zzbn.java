package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.zzan;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class zzbn extends zzan {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final WeakReference f23727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ResultReceiver f23728g;

    @Override // com.google.android.gms.internal.play_billing.zzao
    public final void g(Bundle bundle) throws RemoteException {
        ResultReceiver resultReceiver = this.f23728g;
        if (resultReceiver == null) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unable to send result for in-app messaging");
            return;
        }
        if (bundle == null) {
            resultReceiver.send(0, null);
            return;
        }
        Activity activity = (Activity) this.f23727f.get();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("KEY_LAUNCH_INTENT");
        if (activity == null || pendingIntent == null) {
            resultReceiver.send(0, null);
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unable to launch intent for in-app messaging");
            return;
        }
        try {
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent.putExtra("in_app_message_result_receiver", resultReceiver);
            intent.putExtra("IN_APP_MESSAGE_INTENT", pendingIntent);
            activity.startActivity(intent);
        } catch (CancellationException e10) {
            this.f23728g.send(0, null);
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception caught while launching intent for in-app messaging.", e10);
        }
    }
}

package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.zzae;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class zzbk extends zzae {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final WeakReference f14243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ResultReceiver f14244g;

    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            this.f14244g.send(6, null);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Response bundle doesn't contain a response code");
            this.f14244g.send(6, bundle);
            return;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unable to launch intent for external offer dialog" + iB);
            this.f14244g.send(iB, bundle);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("EXTERNAL_PAYMENT_DIALOG_INTENT");
        if (pendingIntent == null) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "The PendingIntent for the external offer dialog is null");
            Bundle bundle2 = new Bundle();
            bundle2.putInt("RESPONSE_CODE", 6);
            bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
            this.f14244g.send(6, bundle2);
            return;
        }
        try {
            Activity activity = (Activity) this.f14243f.get();
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
            intent.putExtra("external_payment_dialog_result_receiver", this.f14244g);
            intent.putExtra("external_payment_dialog_pending_intent", pendingIntent);
            activity.startActivity(intent);
        } catch (RuntimeException e5) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Runtime error while launching intent for the external offer dialog.", e5);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("RESPONSE_CODE", 6);
            bundle3.putString("DEBUG_MESSAGE", "An internal error occurred.");
            bundle3.putInt("INTERNAL_LOG_ERROR_REASON", Z2.e1.zza());
            bundle3.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("%s: %s", e5.getClass().getName(), com.google.android.gms.internal.play_billing.p.b(e5.getMessage())));
            this.f14244g.send(6, bundle3);
        }
    }
}

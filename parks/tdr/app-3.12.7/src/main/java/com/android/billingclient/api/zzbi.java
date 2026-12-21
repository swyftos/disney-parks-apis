package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.C3042p;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.zzaa;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class zzbi extends zzaa {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final WeakReference f23717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ResultReceiver f23718g;

    @Override // com.google.android.gms.internal.play_billing.zzab
    public final void g(Bundle bundle) throws RemoteException {
        if (bundle == null) {
            this.f23718g.send(6, null);
            return;
        }
        if (!bundle.containsKey("RESPONSE_CODE")) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Response bundle doesn't contain a response code");
            this.f23718g.send(6, bundle);
            return;
        }
        int iB = com.google.android.gms.internal.play_billing.G.b(bundle, "BillingClient");
        if (iB != 0) {
            com.google.android.gms.internal.play_billing.G.l("BillingClient", "Unable to launch intent for alternative billing only dialog" + iB);
            this.f23718g.send(iB, bundle);
            return;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
        if (pendingIntent == null) {
            com.google.android.gms.internal.play_billing.G.k("BillingClient", "User has acknowledged the alternative billing only dialog before.");
            this.f23718g.send(0, bundle);
            return;
        }
        try {
            Activity activity = (Activity) this.f23717f.get();
            Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivityV2.class);
            intent.putExtra("alternative_billing_only_dialog_result_receiver", this.f23718g);
            intent.putExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT", pendingIntent);
            activity.startActivity(intent);
        } catch (RuntimeException e10) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Runtime error while launching intent for alternative billing only dialog.", e10);
            Bundle bundle2 = new Bundle();
            bundle2.putInt("RESPONSE_CODE", 6);
            bundle2.putString("DEBUG_MESSAGE", "An internal error occurred.");
            bundle2.putInt("INTERNAL_LOG_ERROR_REASON", Z2.RUNTIME_EXCEPTION_ON_LAUNCHING_ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT.zza());
            bundle2.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("%s: %s", e10.getClass().getName(), C3042p.b(e10.getMessage())));
            this.f23718g.send(6, bundle2);
        }
    }
}

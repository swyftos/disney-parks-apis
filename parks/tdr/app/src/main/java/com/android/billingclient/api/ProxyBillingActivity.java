package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.g3;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ResultReceiver f13977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f13981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f13982f;

    private Z2 a(int i5) {
        if (i5 == -1) {
            return Z2.C1;
        }
        if (i5 == 0) {
            return Z2.D1;
        }
        if (i5 == 3) {
            return Z2.E1;
        }
        if (i5 != 4) {
            return i5 != 5 ? Z2.G1 : Z2.H1;
        }
        return Z2.F1;
    }

    private Intent b(String str) {
        Intent intent = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
        intent.setPackage(getApplicationContext().getPackageName());
        intent.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", str);
        return intent;
    }

    private Intent c(Z2 z4, long j5) {
        Intent intentD = d();
        intentD.putExtra("RESPONSE_CODE", 6);
        intentD.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
        C1081g.a aVarD = C1081g.d();
        aVarD.d(6);
        aVarD.b("An internal error occurred.");
        C1081g c1081gA = aVarD.a();
        int i5 = Z.f14010a;
        intentD.putExtra("FAILURE_LOGGING_PAYLOAD", Z.b(z4, 2, c1081gA, null, g3.b).a());
        intentD.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentD.putExtra("billingClientTransactionId", j5);
        intentD.putExtra("wasServiceAutoReconnected", this.f13982f);
        return intentD;
    }

    private Intent d() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i5, int i6, Intent intent) {
        Intent intentC;
        super.onActivityResult(i5, i6, intent);
        if (i5 == 100 || i5 == 110) {
            int iC = com.google.android.gms.internal.play_billing.G.g(intent, "ProxyBillingActivity").c();
            int i7 = -1;
            if (i6 != -1) {
                com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivity", "Activity finished with resultCode " + i6 + " and billing's responseCode: " + iC);
                i7 = i6;
            } else if (iC != 0) {
                i6 = -1;
                com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivity", "Activity finished with resultCode " + i6 + " and billing's responseCode: " + iC);
                i7 = i6;
            }
            if (intent == null) {
                com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivity", "Got null data with resultCode " + i7 + "!");
                intentC = c(a(i7), this.f13981e);
            } else if (intent.getExtras() != null) {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    intentC = b(string);
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                } else {
                    intentC = d();
                    intentC.putExtras(intent.getExtras());
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentC.putExtra("billingClientTransactionId", this.f13981e);
                intentC.putExtra("wasServiceAutoReconnected", this.f13982f);
            } else {
                com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivity", "Got null bundle!");
                intentC = c(Z2.w, this.f13981e);
            }
            if (i5 == 110) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentC);
        } else if (i5 == 101) {
            int iA = com.google.android.gms.internal.play_billing.G.a(intent, "ProxyBillingActivity");
            ResultReceiver resultReceiver = this.f13977a;
            if (resultReceiver != null) {
                resultReceiver.send(iA, intent == null ? null : intent.getExtras());
            }
        } else {
            com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivity", "Got onActivityResult with wrong requestCode: " + i5 + "; skipping...");
        }
        this.f13978b = false;
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        PendingIntent pendingIntent;
        super.onCreate(bundle);
        if (bundle != null) {
            com.google.android.gms.internal.play_billing.G.k("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.f13978b = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.f13977a = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.f13979c = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f13980d = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.f13981e = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.f13982f = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G.k("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f13980d = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.f13979c = true;
                this.f13980d = 110;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.f13977a = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f13980d = 101;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.f13981e = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.f13982f = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        try {
            this.f13978b = true;
            startIntentSenderForResult(pendingIntent.getIntentSender(), this.f13980d, new Intent(), 0, 0, 0);
        } catch (IntentSender.SendIntentException e5) {
            com.google.android.gms.internal.play_billing.G.m("ProxyBillingActivity", "Got exception while trying to start a purchase flow.", e5);
            ResultReceiver resultReceiver = this.f13977a;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentC = c(Z2.a2, this.f13981e);
                if (this.f13979c) {
                    intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentC);
            }
            this.f13978b = false;
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.f13978b) {
            Intent intentD = d();
            intentD.putExtra("RESPONSE_CODE", 1);
            intentD.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            if (this.f13979c) {
                intentD.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i5 = this.f13980d;
            if (i5 == 110 || i5 == 100) {
                intentD.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentD.putExtra("billingClientTransactionId", this.f13981e);
            }
            sendBroadcast(intentD);
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f13977a;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.f13978b);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.f13979c);
        bundle.putInt("activity_code", this.f13980d);
        bundle.putLong("billingClientTransactionId", this.f13981e);
        bundle.putBoolean("wasServiceAutoReconnected", this.f13982f);
    }
}

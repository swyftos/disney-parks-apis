package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.view.ComponentActivity;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.internal.play_billing.Z2;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivityV2 extends ComponentActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p027c.c f23461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p027c.c f23462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p027c.c f23463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ResultReceiver f23464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ResultReceiver f23465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ResultReceiver f23466f;

    final void a1(p027c.a aVar) {
        Intent data = aVar.getData();
        int iC = com.google.android.gms.internal.play_billing.G.g(data, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f23464d;
        if (resultReceiver != null) {
            resultReceiver.send(iC, data == null ? null : data.getExtras());
        }
        if (aVar.getResultCode() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + aVar.getResultCode() + " and billing's responseCode: " + iC);
        }
        finish();
    }

    final void b1(p027c.a aVar) {
        Intent data = aVar.getData();
        int iC = com.google.android.gms.internal.play_billing.G.g(data, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f23465e;
        if (resultReceiver != null) {
            resultReceiver.send(iC, data == null ? null : data.getExtras());
        }
        if (aVar.getResultCode() != -1 || iC != 0) {
            com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivityV2", String.format("External offer dialog finished with resultCode: %s and billing's responseCode: %s", Integer.valueOf(aVar.getResultCode()), Integer.valueOf(iC)));
        }
        finish();
    }

    final void c1(p027c.a aVar) {
        Intent data = aVar.getData();
        Bundle extras = data == null ? null : data.getExtras();
        if (aVar.getResultCode() != -1) {
            if (extras == null) {
                extras = new Bundle();
            }
            com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivityV2", String.format("External offer flow finished with resultCode: %s", Integer.valueOf(aVar.getResultCode())));
            extras.putInt("INTERNAL_LOG_ERROR_REASON", Z2.ERROR_IN_ACTIVITY_RESULT.zza());
            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", String.format("External offer flow finished with error resultCode: %s", Integer.valueOf(aVar.getResultCode())));
        }
        int iC = com.google.android.gms.internal.play_billing.G.g(data, "ProxyBillingActivityV2").c();
        ResultReceiver resultReceiver = this.f23466f;
        if (resultReceiver != null) {
            resultReceiver.send(iC, extras);
        } else {
            com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivityV2", "External offer flow result receiver is null");
        }
        if (iC != 0) {
            com.google.android.gms.internal.play_billing.G.l("ProxyBillingActivityV2", String.format("External offer flow finished with billing responseCode: %s", Integer.valueOf(iC)));
        }
        finish();
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f23461a = registerForActivityResult(new p040d.e(), new p027c.b() { // from class: com.android.billingclient.api.k0
            @Override // p027c.b
            public final void a(Object obj) {
                this.f23607a.a1((p027c.a) obj);
            }
        });
        this.f23462b = registerForActivityResult(new p040d.e(), new p027c.b() { // from class: com.android.billingclient.api.l0
            @Override // p027c.b
            public final void a(Object obj) {
                this.f23659a.b1((p027c.a) obj);
            }
        });
        this.f23463c = registerForActivityResult(new p040d.e(), new p027c.b() { // from class: com.android.billingclient.api.m0
            @Override // p027c.b
            public final void a(Object obj) {
                this.f23660a.c1((p027c.a) obj);
            }
        });
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.f23464d = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.f23465e = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.f23466f = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
                return;
            }
            return;
        }
        com.google.android.gms.internal.play_billing.G.k("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.f23464d = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            this.f23461a.a(new c.g.a(pendingIntent).a());
        } else if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.f23465e = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            this.f23462b.a(new c.g.a(pendingIntent2).a());
        } else if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.f23466f = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            this.f23463c.a(new c.g.a(pendingIntent3).a());
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.f23464d;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.f23465e;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.f23466f;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
    }
}

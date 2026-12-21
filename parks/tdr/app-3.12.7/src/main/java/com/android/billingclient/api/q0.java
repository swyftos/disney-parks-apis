package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.AbstractC3091z;
import com.google.android.gms.internal.play_billing.C3039o1;
import com.google.android.gms.internal.play_billing.EnumC3001g3;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.Z2;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class q0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ r0 f23673c;

    q0(r0 r0Var, boolean z10) {
        Objects.requireNonNull(r0Var);
        this.f23673c = r0Var;
        this.f23672b = z10;
    }

    private final void d(Bundle bundle, C2497g c2497g, int i10, EnumC3001g3 enumC3001g3, long j10, boolean z10) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.f23673c.f23678c.c(R2.E(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), C3039o1.a()), j10, z10);
            } else {
                this.f23673c.f23678c.c(Z.b(Z2.BILLING_RESULT_RECEIVED_FROM_PHONESKY, i10, c2497g, null, enumC3001g3), j10, z10);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f23671a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f23672b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f23671a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        q0 q0Var;
        try {
            try {
                if (this.f23671a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    q0Var = this;
                    context.registerReceiver(q0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.f23672b ? 4 : 2);
                } else {
                    q0Var = this;
                    context.registerReceiver(q0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                q0Var.f23671a = true;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized void c(Context context) {
        if (!this.f23671a) {
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f23671a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b10;
        EnumC3001g3 enumC3001g3;
        int i10;
        C2497g c2497gG;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b10 = 2;
                } else {
                    b10 = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b10 = 0;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            enumC3001g3 = EnumC3001g3.PURCHASES_UPDATED_ACTION;
        } else if (b10 != 1) {
            enumC3001g3 = b10 != 2 ? EnumC3001g3.BROADCAST_ACTION_UNSPECIFIED : EnumC3001g3.ALTERNATIVE_BILLING_ACTION;
        } else {
            enumC3001g3 = EnumC3001g3.LOCAL_PURCHASES_UPDATED_ACTION;
        }
        EnumC3001g3 enumC3001g4 = enumC3001g3;
        EnumC3001g3 enumC3001g5 = EnumC3001g3.LOCAL_PURCHASES_UPDATED_ACTION;
        if (enumC3001g4.equals(enumC3001g5) || enumC3001g4.equals(EnumC3001g3.ALTERNATIVE_BILLING_ACTION)) {
            i10 = 2;
        } else {
            i10 = enumC3001g4.equals(EnumC3001g3.PURCHASES_UPDATED_ACTION) ? 32 : 1;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Bundle is null.");
            r0 r0Var = this.f23673c;
            a0 a0Var = r0Var.f23678c;
            Z2 z10 = Z2.NULL_BUNDLE_IN_BROADCAST_RECEIVER;
            C2497g c2497g = c0.f23546h;
            a0Var.b(Z.b(z10, i10, c2497g, null, enumC3001g4));
            if (r0Var.f23677b != null) {
                r0Var.f23677b.a(c2497g, null);
                return;
            }
            return;
        }
        if (i10 == 2) {
            int i11 = com.google.android.gms.internal.play_billing.G.f28781a;
            C2497g.a aVarD = C2497g.d();
            aVarD.d(com.google.android.gms.internal.play_billing.G.b(intent.getExtras(), "BillingBroadcastManager"));
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Unexpected null bundle received!");
            } else {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    com.google.android.gms.internal.play_billing.G.k("BillingBroadcastManager", "getLaunchBillingFlowSubResponseCodeFromBundle() got null response code, assuming OK");
                } else {
                    if (obj instanceof Integer) {
                        iIntValue = ((Integer) obj).intValue();
                    } else {
                        com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName()));
                    }
                    aVarD.c(iIntValue);
                    aVarD.b(com.google.android.gms.internal.play_billing.G.h(intent.getExtras(), "BillingBroadcastManager"));
                    c2497gG = aVarD.a();
                }
            }
            iIntValue = 0;
            aVarD.c(iIntValue);
            aVarD.b(com.google.android.gms.internal.play_billing.G.h(intent.getExtras(), "BillingBroadcastManager"));
            c2497gG = aVarD.a();
        } else {
            c2497gG = com.google.android.gms.internal.play_billing.G.g(intent, "BillingBroadcastManager");
        }
        C2497g c2497g2 = c2497gG;
        long j10 = extras.getLong("billingClientTransactionId", 0L);
        boolean z11 = extras.getBoolean("wasServiceAutoReconnected", false);
        if (enumC3001g4.equals(EnumC3001g3.PURCHASES_UPDATED_ACTION) || enumC3001g4.equals(enumC3001g5)) {
            List<Purchase> listJ = com.google.android.gms.internal.play_billing.G.j(extras);
            if (c2497g2.c() == 0) {
                this.f23673c.f23678c.h(Z.c(i10, enumC3001g4), j10, z11);
            } else {
                d(extras, c2497g2, i10, enumC3001g4, j10, z11);
            }
            this.f23673c.f23677b.a(c2497g2, listJ);
            return;
        }
        if (enumC3001g4.equals(EnumC3001g3.ALTERNATIVE_BILLING_ACTION)) {
            if (c2497g2.c() != 0) {
                d(extras, c2497g2, i10, enumC3001g4, j10, z11);
                this.f23673c.f23677b.a(c2497g2, AbstractC3091z.t());
                return;
            }
            r0 r0Var2 = this.f23673c;
            r0.a(r0Var2);
            r0.e(r0Var2);
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
            r0 r0Var3 = this.f23673c;
            a0 a0Var2 = r0Var3.f23678c;
            Z2 z12 = Z2.MISSING_USER_CHOICE_BILLING_LISTENER;
            C2497g c2497g3 = c0.f23546h;
            a0Var2.c(Z.b(z12, i10, c2497g3, null, enumC3001g4), j10, z11);
            r0Var3.f23677b.a(c2497g3, AbstractC3091z.t());
        }
    }
}

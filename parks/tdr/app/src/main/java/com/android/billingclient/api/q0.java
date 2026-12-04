package com.android.billingclient.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.internal.play_billing.R2;
import com.google.android.gms.internal.play_billing.Z2;
import com.google.android.gms.internal.play_billing.g3;
import com.google.android.gms.internal.play_billing.o1;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class q0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f14194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ r0 f14195c;

    q0(r0 r0Var, boolean z4) {
        Objects.requireNonNull(r0Var);
        this.f14195c = r0Var;
        this.f14194b = z4;
    }

    private final void d(Bundle bundle, C1081g c1081g, int i5, g3 g3Var, long j5, boolean z4) {
        try {
            if (bundle.getByteArray("FAILURE_LOGGING_PAYLOAD") != null) {
                this.f14195c.f14200c.c(R2.E(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"), o1.a()), j5, z4);
            } else {
                this.f14195c.f14200c.c(Z.b(Z2.x, i5, c1081g, null, g3Var), j5, z4);
            }
        } catch (Throwable unused) {
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Failed parsing Api failure.");
        }
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.f14193a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, true != this.f14194b ? 4 : 2);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.f14193a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Context context, IntentFilter intentFilter, String str) {
        q0 q0Var;
        try {
            try {
                if (this.f14193a) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    q0Var = this;
                    context.registerReceiver(q0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != this.f14194b ? 4 : 2);
                } else {
                    q0Var = this;
                    context.registerReceiver(q0Var, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                }
                q0Var.f14193a = true;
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
        if (!this.f14193a) {
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Receiver is not registered.");
        } else {
            context.unregisterReceiver(this);
            this.f14193a = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        byte b5;
        g3 g3Var;
        int i5;
        C1081g c1081gG;
        int iIntValue;
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1484087650) {
            if (iHashCode != -337612916) {
                if (iHashCode == 345207161 && action.equals("com.android.vending.billing.ALTERNATIVE_BILLING")) {
                    b5 = 2;
                } else {
                    b5 = -1;
                }
            } else if (action.equals("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED")) {
                b5 = 1;
            } else {
                b5 = -1;
            }
        } else if (action.equals("com.android.vending.billing.PURCHASES_UPDATED")) {
            b5 = 0;
        } else {
            b5 = -1;
        }
        if (b5 == 0) {
            g3Var = g3.c;
        } else if (b5 != 1) {
            g3Var = b5 != 2 ? g3.b : g3.e;
        } else {
            g3Var = g3.d;
        }
        g3 g3Var2 = g3Var;
        g3 g3Var3 = g3.d;
        if (g3Var2.equals(g3Var3) || g3Var2.equals(g3.e)) {
            i5 = 2;
        } else {
            i5 = g3Var2.equals(g3.c) ? 32 : 1;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "Bundle is null.");
            r0 r0Var = this.f14195c;
            a0 a0Var = r0Var.f14200c;
            Z2 z4 = Z2.l;
            C1081g c1081g = c0.f14068h;
            a0Var.b(Z.b(z4, i5, c1081g, null, g3Var2));
            if (r0Var.f14199b != null) {
                r0Var.f14199b.a(c1081g, null);
                return;
            }
            return;
        }
        if (i5 == 2) {
            int i6 = com.google.android.gms.internal.play_billing.G.a;
            C1081g.a aVarD = C1081g.d();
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
                    c1081gG = aVarD.a();
                }
            }
            iIntValue = 0;
            aVarD.c(iIntValue);
            aVarD.b(com.google.android.gms.internal.play_billing.G.h(intent.getExtras(), "BillingBroadcastManager"));
            c1081gG = aVarD.a();
        } else {
            c1081gG = com.google.android.gms.internal.play_billing.G.g(intent, "BillingBroadcastManager");
        }
        C1081g c1081g2 = c1081gG;
        long j5 = extras.getLong("billingClientTransactionId", 0L);
        boolean z5 = extras.getBoolean("wasServiceAutoReconnected", false);
        if (g3Var2.equals(g3.c) || g3Var2.equals(g3Var3)) {
            List<Purchase> listJ = com.google.android.gms.internal.play_billing.G.j(extras);
            if (c1081g2.c() == 0) {
                this.f14195c.f14200c.h(Z.c(i5, g3Var2), j5, z5);
            } else {
                d(extras, c1081g2, i5, g3Var2, j5, z5);
            }
            this.f14195c.f14199b.a(c1081g2, listJ);
            return;
        }
        if (g3Var2.equals(g3.e)) {
            if (c1081g2.c() != 0) {
                d(extras, c1081g2, i5, g3Var2, j5, z5);
                this.f14195c.f14199b.a(c1081g2, com.google.android.gms.internal.play_billing.z.t());
                return;
            }
            r0 r0Var2 = this.f14195c;
            r0.a(r0Var2);
            r0.e(r0Var2);
            com.google.android.gms.internal.play_billing.G.l("BillingBroadcastManager", "AlternativeBillingListener and UserChoiceBillingListener is null.");
            r0 r0Var3 = this.f14195c;
            a0 a0Var2 = r0Var3.f14200c;
            Z2 z6 = Z2.S0;
            C1081g c1081g3 = c0.f14068h;
            a0Var2.c(Z.b(z6, i5, c1081g3, null, g3Var2), j5, z5);
            r0Var3.f14199b.a(c1081g3, com.google.android.gms.internal.play_billing.z.t());
        }
    }
}

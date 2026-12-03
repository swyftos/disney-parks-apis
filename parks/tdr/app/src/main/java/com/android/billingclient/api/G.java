package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.X3;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class G implements InterfaceC1078d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ X3 f13955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1077c f13956b;

    G(C1077c c1077c, X3 x4) {
        this.f13955a = x4;
        Objects.requireNonNull(c1077c);
        this.f13956b = c1077c;
    }

    @Override // com.android.billingclient.api.InterfaceC1078d
    public final void a(final C1081g c1081g) {
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection finished with result: " + c1081g.c());
        try {
            this.f13955a.b(c1081g);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception setting completer.", th);
        }
        C1077c c1077c = this.f13956b;
        if (c1077c.f14025G != null) {
            c1077c.O(new Runnable() { // from class: com.android.billingclient.api.F
                @Override // java.lang.Runnable
                public final void run() {
                    G g5 = this.f13953a;
                    try {
                        g5.f13956b.f14025G.a(c1081g);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }

    @Override // com.android.billingclient.api.InterfaceC1078d
    public final void b() {
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection attempt failed.");
        try {
            this.f13955a.b(c0.f14070j);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception setting completer.", th);
        }
        C1077c c1077c = this.f13956b;
        if (c1077c.f14025G != null) {
            c1077c.O(new Runnable() { // from class: com.android.billingclient.api.E
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f13952a.f13956b.f14025G.b();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }
}

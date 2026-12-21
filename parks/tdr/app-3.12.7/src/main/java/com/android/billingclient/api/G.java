package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.X3;
import java.util.Objects;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class G implements InterfaceC2494d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ X3 f23433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2493c f23434b;

    G(C2493c c2493c, X3 x10) {
        this.f23433a = x10;
        Objects.requireNonNull(c2493c);
        this.f23434b = c2493c;
    }

    @Override // com.android.billingclient.api.InterfaceC2494d
    public final void a(final C2497g c2497g) {
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection finished with result: " + c2497g.c());
        try {
            this.f23433a.b(c2497g);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception setting completer.", th);
        }
        C2493c c2493c = this.f23434b;
        if (c2493c.f23503G != null) {
            c2493c.O(new Runnable() { // from class: com.android.billingclient.api.F
                @Override // java.lang.Runnable
                public final void run() {
                    G g10 = this.f23431a;
                    try {
                        g10.f23434b.f23503G.a(c2497g);
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception calling onBillingSetupFinished.", th2);
                    }
                }
            });
        }
    }

    @Override // com.android.billingclient.api.InterfaceC2494d
    public final void b() {
        com.google.android.gms.internal.play_billing.G.k("BillingClient", "Reconnection attempt failed.");
        try {
            this.f23433a.b(c0.f23548j);
        } catch (Throwable th) {
            com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception setting completer.", th);
        }
        C2493c c2493c = this.f23434b;
        if (c2493c.f23503G != null) {
            c2493c.O(new Runnable() { // from class: com.android.billingclient.api.E
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.f23430a.f23434b.f23503G.b();
                    } catch (Throwable th2) {
                        com.google.android.gms.internal.play_billing.G.m("BillingClient", "Exception calling onBillingServiceDisconnected.", th2);
                    }
                }
            });
        }
    }
}

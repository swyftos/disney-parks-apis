package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class A1 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m4 f29477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29479c;

    A1(m4 m4Var) {
        C2608m.l(m4Var);
        this.f29477a = m4Var;
    }

    public final void b() {
        this.f29477a.g();
        this.f29477a.a().h();
        if (this.f29478b) {
            return;
        }
        this.f29477a.f().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.f29479c = this.f29477a.Y().m();
        this.f29477a.b().v().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f29479c));
        this.f29478b = true;
    }

    public final void c() {
        this.f29477a.g();
        this.f29477a.a().h();
        this.f29477a.a().h();
        if (this.f29478b) {
            this.f29477a.b().v().a("Unregistering connectivity change receiver");
            this.f29478b = false;
            this.f29479c = false;
            try {
                this.f29477a.f().unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                this.f29477a.b().r().b("Failed to unregister the network broadcast receiver", e10);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f29477a.g();
        String action = intent.getAction();
        this.f29477a.b().v().b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.f29477a.b().w().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zM = this.f29477a.Y().m();
        if (this.f29479c != zM) {
            this.f29479c = zM;
            this.f29477a.a().z(new RunnableC3234z1(this, zM));
        }
    }
}

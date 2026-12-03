package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class D2 implements Runnable {
    final /* synthetic */ Bundle a;
    final /* synthetic */ U2 b;

    D2(U2 u2, Bundle bundle) {
        this.b = u2;
        this.a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        U2 u2 = this.b;
        Bundle bundle = this.a;
        u2.h();
        u2.i();
        C0819m.l(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        C0819m.f(string);
        C0819m.f(string2);
        C0819m.l(bundle.get("value"));
        if (!u2.a.o()) {
            u2.a.b().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        p4 p4Var = new p4(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            C1423v c1423vW0 = u2.a.N().w0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            u2.a.L().s(new C1331d(bundle.getString("app_id"), string2, p4Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), u2.a.N().w0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), c1423vW0, bundle.getLong("time_to_live"), u2.a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}

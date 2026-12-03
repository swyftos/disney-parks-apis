package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class E2 implements Runnable {
    final /* synthetic */ Bundle a;
    final /* synthetic */ U2 b;

    E2(U2 u2, Bundle bundle) {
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
        String strF = C0819m.f(bundle.getString("name"));
        if (!u2.a.o()) {
            u2.a.b().v().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            u2.a.L().s(new C1331d(bundle.getString("app_id"), "", new p4(strF, 0L, null, ""), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), u2.a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), "", bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}

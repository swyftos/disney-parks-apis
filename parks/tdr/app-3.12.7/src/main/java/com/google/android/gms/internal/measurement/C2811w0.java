package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2811w0 extends AbstractRunnableC2804v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Bundle f27693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Activity f27694f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ E0 f27695g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C2811w0(E0 e10, Bundle bundle, Activity activity) {
        super(e10.f27081a, true);
        this.f27695g = e10;
        this.f27693e = bundle;
        this.f27694f = activity;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC2804v0
    final void a() throws RemoteException {
        Bundle bundle;
        if (this.f27693e != null) {
            bundle = new Bundle();
            if (this.f27693e.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f27693e.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((zzcc) C2608m.l(this.f27695g.f27081a.f27100i)).onActivityCreated(ObjectWrapper.r4(this.f27694f), bundle, this.f27679b);
    }
}

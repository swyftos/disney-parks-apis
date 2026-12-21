package S4;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.measurement.internal.C3199s1;
import com.google.android.gms.measurement.internal.W1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f11112a;

    public i(h hVar) {
        C2608m.l(hVar);
        this.f11112a = hVar;
    }

    public final void a(Context context, Intent intent) {
        W1 w1H = W1.H(context, null, null);
        C3199s1 c3199s1B = w1H.b();
        if (intent == null) {
            c3199s1B.w().a("Receiver called with null intent");
            return;
        }
        w1H.d();
        String action = intent.getAction();
        c3199s1B.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c3199s1B.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            c3199s1B.v().a("Starting wakeful intent.");
            this.f11112a.a(context, className);
        }
    }
}

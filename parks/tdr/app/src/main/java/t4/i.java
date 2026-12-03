package T4;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.measurement.internal.C1410s1;
import com.google.android.gms.measurement.internal.W1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i {
    private final h a;

    public i(h hVar) {
        C0819m.l(hVar);
        this.a = hVar;
    }

    public final void a(Context context, Intent intent) {
        W1 w1H = W1.H(context, null, null);
        C1410s1 c1410s1B = w1H.b();
        if (intent == null) {
            c1410s1B.w().a("Receiver called with null intent");
            return;
        }
        w1H.d();
        String action = intent.getAction();
        c1410s1B.v().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                c1410s1B.w().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            c1410s1B.v().a("Starting wakeful intent.");
            this.a.a(context, className);
        }
    }
}

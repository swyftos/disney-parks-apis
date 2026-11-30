package qe;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.GoogleApiAvailability;
import io.flutter.plugin.common.PluginRegistry;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class k implements PluginRegistry.ActivityResultListener {
    private static k b;
    private final List<o> a = new CopyOnWriteArrayList();

    private k() {
    }

    public static synchronized k b() {
        try {
            if (b == null) {
                b = new k();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b;
    }

    private boolean d(Context context) {
        try {
            return GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(context) == 0;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }

    public o a(Context context, boolean z, r rVar) {
        if (!z && d(context)) {
            return new j(context, rVar);
        }
        return new p(context, rVar);
    }

    public void c(Context context, boolean z, w wVar, pe.a aVar) {
        a(context, z, null).b(wVar, aVar);
    }

    public void e(Context context, s sVar) {
        if (context == null) {
            sVar.b(pe.b.locationServicesDisabled);
        }
        a(context, false, null).a(sVar);
    }

    public void f(o oVar, Activity activity, w wVar, pe.a aVar) {
        this.a.add(oVar);
        oVar.d(activity, wVar, aVar);
    }

    public void g(o oVar) {
        this.a.remove(oVar);
        oVar.f();
    }

    public boolean onActivityResult(int i, int i2, Intent intent) {
        Iterator<o> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().e(i, i2)) {
                return true;
            }
        }
        return false;
    }
}
